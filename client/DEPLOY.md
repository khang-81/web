# Hướng dẫn Deploy Frontend

Dự án này sử dụng Vue 3 + Vite. Dưới đây là các cách deploy phổ biến:

## 📋 Chuẩn bị

1. Đảm bảo đã cài đặt dependencies:
```bash
cd client
npm install
```

2. Test build local trước khi deploy:
```bash
npm run build
npm run preview
```

## 🚀 Các phương án Deploy

### 1. Deploy lên Vercel (Khuyến nghị - Dễ nhất)

**Cách 1: Deploy qua GitHub**
1. Push code lên GitHub repository
2. Truy cập [vercel.com](https://vercel.com)
3. Đăng nhập bằng GitHub
4. Click "Add New Project"
5. Import repository của bạn
6. Vercel sẽ tự động detect Vite và cấu hình
7. Click "Deploy"

**Cách 2: Deploy bằng Vercel CLI**
```bash
npm install -g vercel
cd client
vercel
```

### 2. Deploy lên Netlify

**Cách 1: Deploy qua GitHub**
1. Push code lên GitHub repository
2. Truy cập [netlify.com](https://netlify.com)
3. Đăng nhập và click "Add new site" > "Import an existing project"
4. Chọn GitHub repository
5. Cấu hình:
   - Build command: `npm run build`
   - Publish directory: `dist`
6. Click "Deploy site"

**Cách 2: Deploy bằng Netlify CLI**
```bash
npm install -g netlify-cli
cd client
npm run build
netlify deploy --prod
```

### 3. Deploy lên GitHub Pages

1. Cài đặt `gh-pages`:
```bash
npm install --save-dev gh-pages
```

2. Thêm script vào `package.json`:
```json
"scripts": {
  "deploy": "npm run build && gh-pages -d dist"
}
```

3. Cập nhật `vite.config.js`:
```js
export default defineConfig({
  base: '/your-repo-name/', // Thay bằng tên repo của bạn
  // ... các config khác
})
```

4. Deploy:
```bash
npm run deploy
```

### 4. Deploy lên Firebase Hosting

1. Cài đặt Firebase CLI:
```bash
npm install -g firebase-tools
```

2. Login và init:
```bash
firebase login
firebase init hosting
```

3. Cấu hình:
   - Public directory: `dist`
   - Single-page app: `Yes`
   - Build command: `npm run build`

4. Deploy:
```bash
npm run build
firebase deploy
```

### 5. Deploy lên Cloudflare Pages

1. Push code lên GitHub/GitLab
2. Truy cập [Cloudflare Dashboard](https://dash.cloudflare.com)
3. Vào Pages > Create a project
4. Connect repository
5. Cấu hình:
   - Build command: `npm run build`
   - Build output directory: `dist`
6. Deploy

## ⚙️ Cấu hình Environment Variables

Nếu bạn cần cấu hình API URL hoặc các biến môi trường:

1. Tạo file `.env.production`:
```
VITE_API_URL=https://your-api-url.com
```

2. Sử dụng trong code:
```js
const apiUrl = import.meta.env.VITE_API_URL
```

3. Thêm vào hosting platform:
   - Vercel: Settings > Environment Variables
   - Netlify: Site settings > Environment variables

## 🔧 Troubleshooting

### Lỗi 404 khi refresh trang
- Đảm bảo đã cấu hình redirects (đã có trong các file config)
- Vercel: File `vercel.json` đã có sẵn
- Netlify: File `netlify.toml` và `public/_redirects` đã có sẵn

### Build failed
- Kiểm tra lỗi trong terminal
- Đảm bảo đã cài đặt đầy đủ dependencies
- Xóa `node_modules` và `package-lock.json`, sau đó `npm install` lại

### Assets không load
- Kiểm tra base path trong `vite.config.js`
- Đảm bảo đường dẫn assets đúng

## 📝 Lưu ý

- File `dist/` sẽ được tạo sau khi chạy `npm run build`
- Không commit folder `dist/` vào git (đã có trong `.gitignore`)
- Mỗi lần deploy, platform sẽ tự động build lại từ source code

