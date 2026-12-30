# 9.1 文件与目录

**★★★★★**　日报导出后，怎么知道文件到底存到了哪里？

跟敲时在本包新建 Class `PathFilesDemo`。用 `Path.of`、`resolve` 拼路径，用 `toAbsolutePath` 确认工作目录。通过 `Files` 创建目录、复制、移动、删除练习文件。

**改一处看结果**　重复运行两次，观察目录已存在和目标文件已存在时的差异。删掉本次生成的副本，再执行一次 `deleteIfExists`。

**过关标准**　能找到输出文件，解释为什么只创建了 `Path` 却没有文件。遇到旧接口会在 `File` 和 `Path` 间转换即可。

参考阅读 · [使用 Files](https://liaoxuefeng.com/books/java/io/files/index.html) · [File 对象](https://liaoxuefeng.com/books/java/io/file/index.html)

[返回 IO 目录](../README.md) · [下一节 · 小文本与 UTF-8](../lesson02_text_files/README.md)
