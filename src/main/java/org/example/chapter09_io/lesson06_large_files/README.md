# 9.6 大文件逐行统计

**★★★★☆**　对账文件有几十万行，只想知道订单笔数和金额，内存里需要保存什么？

跟敲时在本包新建 Class `LargeFileDemo`。沿用第 4 节的读法，边读边累计。再对照 `Files.lines` 和熟悉的 Stream 操作，学习如何关闭文件支持的 Stream。

**改一处看结果**　用同一批记录分别运行两种写法，核对结果。把其中一行的金额改坏，观察何时发现错误、怎样定位行号。

**过关标准**　无需先把所有行收集到 List。能解释为什么终止操作完成后仍要关闭 `Files.lines` 返回的流。

参考阅读 · [使用 Files](https://liaoxuefeng.com/books/java/io/files/index.html) · [Reader](https://liaoxuefeng.com/books/java/io/reader/index.html)

[返回 IO 目录](../README.md) · [下一节 · 上传与下载的 IO 基础](../lesson07_file_transfer/README.md)
