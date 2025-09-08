<template>
    <div class="file-upload-component">
        裁剪上传文件，失败
      <div class="upload-area">
        <input
          type="file"
          ref="fileInput"
          @change="handleFileChange"
          accept="image/*"
          multiple="false"
        />
        <canvas v-if="cropperImage" ref="canvasRef" class="cropper-canvas"></canvas>
      </div>
      <div class="divider"></div>
      <div class="preview-area">
        <img v-if="previewImage" :src="previewImage" alt="Preview" class="preview-image" />
      </div>
      <button @click="handleUpload">上传文件</button>
    </div>
  </template>
  
  <script setup>
  import { ref, onMounted } from 'vue';
  
  const fileInput = ref(null);
  const canvasRef = ref(null);
  const cropperImage = ref('');
  const previewImage = ref('');
  let img = new Image();
  
  const handleFileChange = (e) => {
    const file = e.target.files[0];
    if (file) {
      const reader = new FileReader();
      reader.onload = (event) => {
        cropperImage.value = event.target.result;
        img.src = event.target.result;
        img.onload = () => {
          drawImageOnCanvas();
        };
      };
      reader.readAsDataURL(file);
    }
  };
  
  const drawImageOnCanvas = () => {
    const canvas = canvasRef.value;
    const ctx = canvas.getContext('2d');
    canvas.width = img.width;
    canvas.height = img.height;
    ctx.drawImage(img, 0, 0, img.width, img.height);
  
    // 模拟裁剪区域，这里简单假设裁剪为正方形
    const cropX = 0;
    const cropY = 0;
    const cropWidth = Math.min(img.width, img.height);
    const cropHeight = cropWidth;
  
    const croppedCanvas = document.createElement('canvas');
    const croppedCtx = croppedCanvas.getContext('2d');
    croppedCanvas.width = cropWidth;
    croppedCanvas.height = cropHeight;
    croppedCtx.drawImage(img, cropX, cropY, cropWidth, cropHeight, 0, 0, cropWidth, cropHeight);
    previewImage.value = croppedCanvas.toDataURL('image/jpeg');
  };
  
  const handleUpload = () => {
    if (previewImage.value) {
      const byteCharacters = atob(previewImage.value.split(',')[1]);
      const byteNumbers = new Array(byteCharacters.length);
      for (let i = 0; i < byteCharacters.length; i++) {
        byteNumbers[i] = byteCharacters.charCodeAt(i);
      }
      const byteArray = new Uint8Array(byteNumbers);
      const blob = new Blob([byteArray], { type: 'image/jpeg' });
      const file = new File([blob], 'cropped_image.jpg', { type: 'image/jpeg' });
      console.log('裁剪后的文件:', file);
      // 这里可以添加实际的上传逻辑
    }
  };
  </script>
  
  <style scoped>
  .file-upload-component {
    display: flex;
    width: 100%;
    height: 100%;
    border: 1px solid #ccc;
  }
  
  .upload-area {
    flex: 1;
    padding: 10px;
    position: relative;
  }
  
  .divider {
    width: 1px;
    background-color: #ccc;
  }
  
  .preview-area {
    flex: 1;
    display: flex;
    justify-content: center;
    align-items: center;
    padding: 10px;
  }
  
  .preview-image {
    width: 200px;
    height: 200px;
    border-radius: 50%;
    object-fit: cover;
  }
  
  button {
    position: absolute;
    bottom: 10px;
    right: 10px;
    padding: 10px 20px;
    background-color: #007bff;
    color: white;
    border: none;
    cursor: pointer;
  }
  
  .cropper-canvas {
    max-width: 100%;
  }
  </style>    