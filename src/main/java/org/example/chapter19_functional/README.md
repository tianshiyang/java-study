# 19 函数式编程

[教程原文](https://liaoxuefeng.com/books/java/functional/index.html)

## 第一阶段 · 业务开发

复用[订单练习](../chapter08_collection/practice_order_system/OrderDemo.java)的数据。每次先预测输出，再运行代码，最后改一组边界数据验证。表中的课次按实战顺序排列，目录编号对应教程。

| 课次 | 对应目录 | 业务练习 | 验收要点 |
| --- | --- | --- | --- |
| 1 | [19.1 Lambda](section01_basic/README.md) | 给同一个订单查询方法传入不同筛选条件 | 用 `Predicate<Order>` 写条件，理解参数类型推断和外部局部变量限制。认识 `Function`、`Consumer`、`Supplier` |
| 2 | [19.2 方法引用](section02_method_ref/README.md) | 提取订单号、计算实付金额、创建结果列表 | 把 `Order::orderNo`、`service::calculatePaidAmount`、`ArrayList::new` 写回 Lambda |
| 3 | [创建流](section03_stream/lesson01_create/README.md) · [过滤](section03_stream/lesson03_filter/README.md) · [转换](section03_stream/lesson02_map/README.md) | 从订单列表提取待发货订单号 | 跟踪每一步的类型，验证延迟执行、流只能消费一次、`toList()` 与可修改列表的区别 |
| 4 | [19.3.6 查询与排序](section03_stream/lesson06_other/README.md) | 判断是否有待支付订单，找出优先发货的前 3 单 | 练习 `anyMatch`、`allMatch`、`findFirst`、`Optional`、`sorted`、`skip`、`limit`，验证空列表和同分排序 |
| 5 | [19.3.4 汇总](section03_stream/lesson04_reduce/README.md) | 统计有效订单数、总实付和最大实付 | 练习 `count`、`mapToInt`、`sum`、`max`、`reduce`，区分无订单和实付为零 |
| 6 | [19.3.5 收集结果](section03_stream/lesson05_to_collection/README.md) | 按订单号建索引，按用户分组，统计各状态数量 | 用 `toMap` 保留首单和输入顺序，用 `groupingBy`、`counting`、`summingInt` 汇总，补齐未出现的状态 |
| 7 | [展开明细](section03_stream/lesson02_map/README.md) · [去重](section03_stream/lesson06_other/README.md) | 汇总商品销量，列出购买过指定商品的用户 ID | 用 `flatMap` 展开订单明细，按数量累加。用 `distinct` 对用户 ID 去重，验证重复购买 |

### 综合练习

用第 8 章的订单样例实现消费排行榜、商品销量和购买用户查询。对照[原实现](../chapter08_collection/practice_order_system/OrderService.java)核对结果。空订单、重复订单、重复购买、仅有取消订单的用户和同分排名都要单独验证。

## 后续阶段

- 第二阶段练习动态组合条件、多级分组、空值处理，以及在 Java 内存与数据库之间选择排序、聚合和分页的位置。
- 第三阶段研究流的延迟执行、短路、收集器实现和并行流的适用条件。

## 教程目录

- [19.1 Lambda基础](section01_basic/README.md)
- [19.2 方法引用](section02_method_ref/README.md)
- [19.3 使用Stream](section03_stream/README.md)
