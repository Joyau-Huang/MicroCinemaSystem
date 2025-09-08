package com.huang.utils;

import com.aliyun.oss.ClientException;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.OSSException;
import com.aliyun.oss.model.PutObjectRequest;
import com.aliyun.oss.model.PutObjectResult;

import java.io.InputStream;

public class AliYunOssUtil {
    // 把常量抽取到成员变量位置
    private static final String ENDPOINT = "oss-cn-beijing.aliyuncs.com"; // 服务器
    private static final String ACCESS_KEY_ID = "******"; // 密钥id
    private static final String ACCESS_KEY_SECRET = "*****"; // 密钥
    private static final String BUCKET_NAME = "joyau-bysj-csb"; // bucket名称

    /**
     * 方法传入文件名和一个输入流
     * 返回上传之后的URL
     */
    public static String uploadFile(String objectName, InputStream is) throws Exception {
        OSS ossClient = new OSSClientBuilder().build(ENDPOINT, ACCESS_KEY_ID, ACCESS_KEY_SECRET);
        // 定义返回的url
        String url = "";
        try {
            PutObjectRequest putObjectRequest = new PutObjectRequest(BUCKET_NAME, objectName, is);
            PutObjectResult result = ossClient.putObject(putObjectRequest);
            // 程序没有出错，就手动给url赋值，阿里云oss的url规则是“https://backet名.endpoint名/文件名”
            //------------------------这里拼接可以使用stringBuilder来改进-----------------------------------
            url = "https://" + BUCKET_NAME + "." + ENDPOINT + "/" + objectName;
        } catch (OSSException oe) {
            System.out.println("Caught an OSSException, which means your request made it to OSS, "
                    + "but was rejected with an error response for some reason.");
            System.out.println("Error Message:" + oe.getErrorMessage());
            System.out.println("Error Code:" + oe.getErrorCode());
            System.out.println("Request ID:" + oe.getRequestId());
            System.out.println("Host ID:" + oe.getHostId());
        } catch (ClientException ce) {
            System.out.println("Caught an ClientException, which means the client encountered "
                    + "a serious internal problem while trying to communicate with OSS, "
                    + "such as not being able to access the network.");
            System.out.println("Error Message:" + ce.getMessage());
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
        return url;
    }
}
