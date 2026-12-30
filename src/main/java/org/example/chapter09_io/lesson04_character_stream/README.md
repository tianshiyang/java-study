# 9.4 字符流与缓冲

**★★★★☆**　订单备注包含中文和空行，怎样逐行读取并导出？

跟敲时在本包新建 Class `OrderTextDemo`。优先用 `Files.newBufferedReader` 和 `newBufferedWriter`。已有字节流时，用 `InputStreamReader` 或 `OutputStreamWriter` 指定字符集。

**改一处看结果**　在两条中文记录间加入空行，用 `readLine` 观察空行与文件结尾的差异。写入时观察 `newLine`、`flush` 和 `close` 的作用。

**过关标准**　能读到空行之后的订单，说明谁负责编解码、谁负责缓冲、谁负责关闭。只体验已有包装类的组合。

参考阅读 · [Reader](https://liaoxuefeng.com/books/java/io/reader/index.html) · [Writer](https://liaoxuefeng.com/books/java/io/writer/index.html) · [Filter 模式](https://liaoxuefeng.com/books/java/io/filter/index.html)

[返回 IO 目录](../README.md) · [下一节 · 读取项目资源](../lesson05_classpath/README.md)
