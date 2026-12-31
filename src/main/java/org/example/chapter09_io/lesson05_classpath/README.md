# 9.5 读取项目资源

**★★★★☆**　日报标题模板随应用一起发布，为什么 IDEA 能读到，打成 JAR 后却找不到？

跟敲时在本包新建 Class `TemplateDemo`。将 [io_data](../io_data) 加到运行时 classpath，用 `Class.getResourceAsStream` 读取 `/template.txt`，再复用第 4 节的文本读法。打包实验也在该目录内创建练习 JAR，并显式加入模板。

**改一处看结果**　比较相对包路径和以 `/` 开头的资源路径。分别在 IDEA 和打包后读取，再试一个缺失的资源名。

**过关标准**　切换工作目录后仍能读取模板。能处理返回 `null` 的情况，并把生成的报表写到外部目录。

参考阅读 · [读取 classpath 资源](https://liaoxuefeng.com/books/java/io/classpath/index.html)

[返回 IO 目录](../README.md) · [下一节 · 大文件逐行统计](../lesson06_large_files/README.md)
