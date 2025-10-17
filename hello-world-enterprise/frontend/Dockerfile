FROM node:20-alpine AS build
WORKDIR /usr/src/app
COPY package.json ./
RUN npm install --legacy-peer-deps
COPY angular.json tsconfig*.json karma.conf.js .eslintrc.json .prettierrc ./
COPY src ./src
RUN npm run build -- --configuration production

FROM nginx:1.25-alpine
COPY --from=build /usr/src/app/dist/hello-world-enterprise /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
