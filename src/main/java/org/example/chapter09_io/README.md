# 9 IO

**当前进度 · [第 8 节 · 门店订单对账](lesson08_practice/README.md)**

## 全章共用的练习文件

以项目根目录为工作目录，统一使用 `Path.of("src/main/java/org/example/chapter09_io/io_data")`。读写、复制、移动、删除和模拟上传下载都在这个目录中完成。删除和覆盖只用练习生成的文件或副本。

| 文件 | 用途 |
| --- | --- |
| [store.txt](io_data/store.txt) | UTF-8 中文门店名，练习读取和字节计数 |
| [orders.csv](io_data/orders.csv) | 5 笔已支付订单，含表头、UTC 支付时间和金额（分） |
| [orders-invalid.csv](io_data/orders-invalid.csv) | 第 8 节练习定位错误，第 3 行为空，第 4 行金额无效 |
| [sample.bin](io_data/sample.bin) | 10 字节附件，练习分块复制与传输 |
| [template.txt](io_data/template.txt) | 第 5 节和综合练习使用的日报模板 |
| `report.txt` | 第 2 节的写入目标，可以反复覆盖、追加 |

上一章的门店日报能在控制台看到订单号和金额。现在换个场景，财务要把日报下载到电脑上，下次还要导入一份对账文件。学完本章，你要能决定数据放在哪里、按字节还是按字符处理、一次读多少，以及谁负责关闭资源。

## 学习路线

按 JDK 25 和常见 Java 后台业务安排。星级是学习取舍的依据，按具体业务估计。★★★★★ 要能独立写，★★★★☆ 要会在典型场景使用，★★★☆☆ 做一次实验理解用途，★★☆☆☆ 用到再查，★☆☆☆☆ 本轮跳过。

| 顺序 | 业务问题 | 重点 | 业务频率 | 学完能验证什么 |
| --- | --- | --- | --- | --- |
| 01 | [日报应该存在哪里？](lesson01_path_files/README.md) | `Path`、`Files`、目录与文件操作 | ★★★★★ | 能定位相对路径，重复运行也能处理已有目录和同名文件 |
| 02 | [怎样保存一份中文摘要？](lesson02_text_files/README.md) | 小文件、UTF-8、覆盖和追加 | ★★★★★ | 读回中文，解释字符串长度和文件大小的差异 |
| 03 | [怎样原样复制附件？](lesson03_byte_stream/README.md) | 字节流、读写循环、自动关闭 | ★★★★★ | 最后一块没读满时，副本仍与原件一致 |
| 04 | [怎样逐行读写订单明细？](lesson04_character_stream/README.md) | 字符流、解码、缓冲 | ★★★★☆ | 区分空行和文件末尾，中文跨缓冲区也能读对 |
| 05 | [打成 JAR 后还能读到模板吗？](lesson05_classpath/README.md) | classpath 资源、流的转换 | ★★★★☆ | 更换工作目录后仍能读取，缺少模板时能定位原因 |
| 06 | [对账文件太大怎么办？](lesson06_large_files/README.md) | 逐行累计、`Files.lines`、资源生命周期 | ★★★★☆ | 不收集全部明细也能得到笔数和金额 |
| 07 | [上传和下载时数据往哪儿走？](lesson07_file_transfer/README.md) | 流与文件互传、资源归属 | ★★★★★ | 同一份附件上传再下载，内容一致且调用方的流仍可用 |
| 08 | [综合练习 · 门店对账文件](lesson08_practice/README.md) | 串联导入、汇总和导出 | ★★★★★ | 独立实现 Service，运行 Demo 核对结果 |

## 怎么学

前 7 节依次讲场景和概念、在 IDEA 跟敲、改一个条件做实验、分析易错点、总结。每节目录只放学习计划，示例在聊天里给出，自己创建 Java 文件。第 8 节再做一次独立练习。

边学边用同一批数据。沿用[日期与时间里的门店日报](../chapter10_datetime/lesson06_order_report/README.md)，上海门店 2026-04-01 的三笔订单是 A002、A003、A004，合计 9000 分。只复用样例，无须修改其他章节。

## 遇到任务怎么选

| 需求 | 首选方式 | 要先确认的事 |
| --- | --- | --- |
| 在两个本地路径之间原样复制 | `Files.copy` | 目标已存在时能否替换 |
| 读一份很小的文本摘要 | `Files.readString` | 内容大小和字符集是否明确 |
| 处理大量文本明细 | `BufferedReader` 或 `Files.lines` | 是否能处理完一行就丢弃它 |
| 把输入流原样送到输出流 | `InputStream.transferTo` | 谁打开、谁关闭，传输中要不要检查内容 |

## 和原教程的对应关系

参考[廖雪峰 Java IO](https://liaoxuefeng.com/books/java/io/index.html)。把「使用 Files」提前到第一节，输入和输出成对学。保留同步读写，`java.nio.file` 下常用的文件操作也可以是同步的。

| 补充或选读 | 业务频率 | 本轮安排 |
| --- | --- | --- |
| [File 对象](https://liaoxuefeng.com/books/java/io/file/index.html) | ★★★☆☆ | 第 1 节看懂旧接口与 `Path` 的转换 |
| [Filter 模式](https://liaoxuefeng.com/books/java/io/filter/index.html) | 手写包装类 ★★☆☆☆ | 第 4 节通过缓冲流理解组合，学习价值高 |
| [PrintStream 与 PrintWriter](https://liaoxuefeng.com/books/java/io/print/index.html) | 文件输出 ★★☆☆☆ | 认识已有的 `System.out`，按需查格式化输出 |
| [ZIP](https://liaoxuefeng.com/books/java/io/zip/index.html) | ★★★☆☆ | 批量打包下载时再补 |
| [Java 原生对象序列化](https://liaoxuefeng.com/books/java/io/serialize/index.html) | ★☆☆☆☆ | 本轮跳过，文件交换先用可读文本 |

[返回项目目录](../../../../../../README.md)
