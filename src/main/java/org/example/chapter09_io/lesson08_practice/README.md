# 9.8 综合练习 · 门店订单对账

**业务频率 ★★★★★**　财务上传一份 CSV，选择日期和门店时区，下载一份中文支付日报。同一份明细可以按不同时区查看。

只改 [OrderService.java](OrderService.java)。以项目根目录为工作目录，运行 [OrderDemo.main](OrderDemo.java)，每完成一题就对照对应编号的输出注释。未实现时看到空列表、零、`null` 或空白日报都正常。

Demo 打开 [orders.csv](../io_data/orders.csv) 模拟上传，用内存输出流接收下载。Service 只读写传入的流，调用方负责关闭。无需启动服务器或另存文件。

## 01 · 导入订单 `importOrders`

按 UTF-8 逐行读取，跳过首行表头和空白行。每行按顺序转换为一个 [Order](Order.java)，保留文件顺序。样例只包含已支付订单，字段内没有引号、逗号或换行。

| CSV 字段 | Java 类型 | 第一笔订单 |
| --- | --- | --- |
| orderNo | String | A001 |
| paidAt | Instant | 2026-03-31T15:59:59.999Z |
| amountInCents | long | 1000 |

先核对 5 笔合计 15000 分。这里保留列表是为了重复查询多个时区，内存用量会随订单数增长。只统计一次大文件时可以像第 6 节那样边读边累计。

## 02 · 生成日报 `generateReport`

按传入时区的当地支付日期筛选，包含当天起点，排除次日起点。返回 [OrderReport](OrderReport.java)，保留查询日期、时区和原始订单顺序。无成交时订单号列表为空，总额为 0。

| 日期 | 时区 | 订单号 | 总额（分） |
| --- | --- | --- | ---: |
| 2026-04-01 | Asia/Shanghai | A002、A003、A004 | 9000 |
| 2026-04-01 | America/New_York | A003、A004、A005 | 12000 |
| 2026-04-02 | Asia/Shanghai | A005 | 5000 |
| 2026-04-03 | Asia/Shanghai | 空列表 | 0 |

## 03 · 下载日报 `exportReport`

Demo 已把[模板](../io_data/template.txt)传给构造方法。用时区 ID 填充 `{store}`，用查询日期、订单笔数、总额（分）分别填充 `{date}`、`{count}`、`{amountInCents}`。保留模板换行，按 UTF-8 输出。每次从原模板开始，方法返回时调用方应能读到完整内容。

## 04 · 补充导入校验

回到 `importOrders`。空文件或只有表头时返回空列表。用 [orders-invalid.csv](../io_data/orders-invalid.csv) 检查非法金额。金额无法解析为 `long` 时停止导入，抛出 `IllegalArgumentException`，消息为“第 4 行金额无效”。行号从 1 开始，表头和空行都计入，别把 4 写死。

[返回 IO 目录](../README.md)
