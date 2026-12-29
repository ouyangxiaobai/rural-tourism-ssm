# 乡村旅游与美食导览平台

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/60075) · [GitHub](https://github.com/ouyangxiaobai/rural-tourism-ssm) · [Gitee](https://gitee.com/asdfasdasdfe/rural-tourism-ssm)

游客从首页查找景点、地方美食和住宿信息。运营人员通过 ScenicController、FineFoodController 和 HotelController 维护展示内容，StrategyController 负责攻略。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 旅游首页

![旅游首页](docs/1.jpg)

### 景点浏览

![景点浏览](docs/2.jpg)

### 目的地详情

![目的地详情](docs/3.jpg)

### 搜索结果

![搜索结果](docs/4.jpg)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 26 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE db_rural_vitalization_manager CHARACTER SET utf8mb4;
USE db_rural_vitalization_manager;
SOURCE schema.sql;
~~~

## 部署应用

使用 JDK 8，将 src 设为源码及资源目录，WebContent 设为 Web 根目录。按依赖清单补齐类库后部署到 Tomcat 8.5。 编辑 [数据源](src/config/db.properties) 中的 datasource.connection.username 和 password，确认 src/config 随工程部署。

建议使用隔离的 JDK 8、Tomcat 8.5 和 MySQL 5.7 环境。按文末清单补齐有权使用的依赖，将业务依赖放入 WEB-INF/lib。Servlet 和 JSP API 由容器提供。

若 Tomcat 使用 8080 端口，部署上下文设为 `/RuralVitalizationManager`，访问 `http://localhost:8080/RuralVitalizationManager/`。
请勿将本机数据库口令提交到仓库。

## 功能检查

创建测试景点并添加自有风景照，发布一篇关联攻略。分别从首页和分类入口打开详情，核对图片与文字。

## 原工程依赖清单

下列文件名从原工程提取，仅用于定位依赖，不包含二进制文件。旧工程可能同时保留同一组件的多个版本，部署前请核对兼容性。

~~~text
ant_tangram_ext.jar
aspectjweaver-1.8.9.jar
c3p0-0.9.1.jar
commons-beanutils-1.7.0.jar
commons-codec-1.9.jar
commons-collections-3.2.jar
commons-fileupload-1.3.1.jar
commons-fileupload-1.3.3.jar
commons-io-2.2.jar
commons-io-2.4.jar
commons-lang-2.3.jar
commons-logging-1.1.jar
ezmorph-1.0.4.jar
fastjson-1.2.76.jar
gson-1.6.jar
hamcrest-core-1.3.jar
jackson-annotations-2.8.0.jar
jackson-core-2.8.9.jar
jackson-databind-2.8.9.jar
javax.servlet-api-3.1.0.jar
js.jar
jslint4java-2.0.2.jar
jslint4java-ant-1.4.2.jar
json-lib-2.2.1-jdk15.jar
json-simple-1.1.1.jar
json.jar
jsp-api-2.2.jar
jsqlparser-1.0.jar
jstl-1.2.jar
junit-4.12.jar
log4j.jar
mybatis-3.4.4.jar
mybatis-generator-core-1.3.5.jar
mybatis-spring-1.3.1.jar
mysql-connector-java-5.1.29.jar
pagehelper-5.0.3.jar
spring-aop-4.3.9.RELEASE.jar
spring-aspects-4.3.9.RELEASE.jar
spring-beans-4.3.9.RELEASE.jar
spring-context-4.3.9.RELEASE.jar
spring-core-4.3.9.RELEASE.jar
spring-expression-4.3.9.RELEASE.jar
spring-jdbc-4.3.9.RELEASE.jar
spring-test-4.3.9.RELEASE.jar
spring-tx-4.3.9.RELEASE.jar
spring-web-4.3.9.RELEASE.jar
spring-webmvc-4.3.9.RELEASE.jar
spring-ylrc-1.6.0.jar
ueditor-1.1.2.jar
~~~

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
