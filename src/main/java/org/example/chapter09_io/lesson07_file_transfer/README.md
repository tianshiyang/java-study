# 9.7 上传与下载的 IO 基础

**★★★★★**　上传附件和下载日报，分别是谁提供输入流，谁接收数据？

跟敲时在本包新建 Class `FileTransferDemo`。用本地文件和内存流模拟请求与响应，练习 `Files.copy` 的流重载和 `InputStream.transferTo`。暂不引入 Web 框架。

**改一处看结果**　上传一份附件再下载，检查字节数和文件内容。区分方法自己打开的流与调用方借给方法的流。

**过关标准**　能画出数据流向，解释谁负责关闭资源。知道原样传输和逐块处理各适合什么情况。

参考阅读 · [InputStream](https://liaoxuefeng.com/books/java/io/input-stream/index.html) · [OutputStream](https://liaoxuefeng.com/books/java/io/output-stream/index.html) · [使用 Files](https://liaoxuefeng.com/books/java/io/files/index.html)

[返回 IO 目录](../README.md) · [下一节 · 综合练习 · 门店对账文件](../lesson08_practice/README.md)
