# 9.3 字节流与资源关闭

**★★★★★**　复制 [payment.txt](../io_data/payment.txt) 中的“订单已支付”。文件使用 UTF-8 编码，末尾没有换行，共 15 字节。副本放在同一目录，命名为 `payment-copy.txt`。

在 [ByteStreamDemo.java](ByteStreamDemo.java) 中先体验手动 `close()`，再用 `try-with-resources` 自动关闭。用带缓冲的输出流观察 `flush()` 后能否继续写入。

**改一处看结果**　用 6 字节的数组复制，观察最后一次读取。对比整块写入和只写实际读取字节数的结果。再用 4 字节的数组，比较逐块解码的控制台输出与完整副本。

**过关标准**　能解释读到末尾的 `-1` 和最后一块的长度，通过 `Files.mismatch` 核对副本，理解读写失败时的 `IOException` 和资源关闭。

参考阅读 · [InputStream](https://liaoxuefeng.com/books/java/io/input-stream/index.html) · [OutputStream](https://liaoxuefeng.com/books/java/io/output-stream/index.html)

[返回 IO 目录](../README.md) · [下一节 · 字符流与缓冲](../lesson04_character_stream/README.md)
