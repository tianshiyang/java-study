# 9.3 字节流与资源关闭

**★★★★★**　订单附件可能是图片或 PDF，如何让复制后的文件和原件逐字节相同？

跟敲时在本包新建 Class `ByteStreamDemo`。从程序角度区分输入和输出。用 `InputStream`、`OutputStream` 和 `byte[]` 复制文件，用 `try-with-resources` 关闭自己打开的流。

**改一处看结果**　准备 10 字节输入，把缓冲区改成 4 字节，观察每次 `read` 的返回值。对照整块写入和只写实际读取字节数的结果。

**过关标准**　能解释读到末尾的 `-1` 和最后一块的长度，通过 `Files.mismatch` 核对副本，理解读写失败时的 `IOException` 和资源关闭。

参考阅读 · [InputStream](https://liaoxuefeng.com/books/java/io/input-stream/index.html) · [OutputStream](https://liaoxuefeng.com/books/java/io/output-stream/index.html)

[返回 IO 目录](../README.md) · [下一节 · 字符流与缓冲](../lesson04_character_stream/README.md)
