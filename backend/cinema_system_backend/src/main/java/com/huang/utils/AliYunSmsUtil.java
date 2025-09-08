package com.huang.utils;

import com.aliyun.dysmsapi20170525.Client;
import com.aliyun.dysmsapi20170525.models.SendSmsRequest;
import com.aliyun.tea.TeaException;
import com.aliyun.teaopenapi.models.Config;
import lombok.extern.slf4j.Slf4j;

import static com.huang.constant.ErrorMessage.aliYunSmsClientError;

/**
 * 阿里云短信服务工具类
 * 只有在阿里云绑定了测试号的手机号才能发送成功
 */
@Slf4j
public class AliYunSmsUtil {
    private AliYunSmsUtil() {}
    private static Client createClient() {
        try {
            return new Client(new Config().setAccessKeyId("****")
                    .setAccessKeySecret("****")
                    .setEndpoint("****"));
        } catch (Exception e) {
            log.info(aliYunSmsClientError);
            throw new RuntimeException(e);
        }
    }

    /**
     * 发送测试短信
     * @param phoneNumber 手机号
     * @param verificationCode 验证码
     */
    public static void sendVerificationCode(String phoneNumber, String verificationCode) {
        // List<String> args = java.util.Arrays.asList(args_);
        Client client = createClient();
        SendSmsRequest sendSmsRequest = new SendSmsRequest()
                .setPhoneNumbers(phoneNumber)
                .setSignName("阿里云短信测试")
                .setTemplateCode("SMS_154950909") // 设置模板代码
                .setTemplateParam("{\"code\":\""+verificationCode+"\"}");  // 设置模板参数
        try {
            client.sendSmsWithOptions(sendSmsRequest, new com.aliyun.teautil.models.RuntimeOptions());
            log.warn("verificationCode -> {}", verificationCode);
        } catch (TeaException error) {
            System.out.println(error.getMessage());
            System.out.println(error.getData().get("Recommend"));
            com.aliyun.teautil.Common.assertAsString(error.message);
        } catch (Exception _error) {
            TeaException error = new TeaException(_error.getMessage(), _error);
            System.out.println(error.getMessage());
            System.out.println(error.getData().get("Recommend"));
            com.aliyun.teautil.Common.assertAsString(error.message);
        }
    }
}