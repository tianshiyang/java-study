# 9.2 小文本与 UTF-8

**★★★★★**　把“上海门店，3 笔，9000 分”保存到文件，第二次运行要追加还是覆盖？

跟敲时在本包新建 Class `TextFileDemo`。从 [store.txt](../io_data/store.txt) 读取门店名，在同一目录中写入 `report.txt`，再读回并核对。明确 UTF-8 编码，比较默认覆盖与 `CREATE`、`APPEND` 的组合。

**改一处看结果**　先写两次，再改为追加。检查换行和中文，比较 `String.length()`、编码后的字节数与 `Files.size`。

**过关标准**　能控制已有内容是否保留，知道为什么文件大小不能直接用字符串长度推算。

参考阅读 · [使用 Files](https://liaoxuefeng.com/books/java/io/files/index.html)

[返回 IO 目录](../README.md) · [下一节 · 字节流与资源关闭](../lesson03_byte_stream/README.md)
