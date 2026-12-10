# 3.1.2 构造方法

[教程原文](https://liaoxuefeng.com/books/java/oop/basic/constructor/index.html)

在 [ConstructorDemo.java](ConstructorDemo.java) 中手敲聊天里的 Person 示例，观察字段初值、构造方法重载和 `this(...)` 的执行顺序。

## 进阶练习 · 会议时段

在 [MeetingSlot.java](MeetingSlot.java) 中表示同一天的一段会议。分钟从当天 00:00 起算，满足 `0 <= startMinute < endMinute <= 1440`，结束时刻不计入时段。

- 三参数构造方法接收标题、开始分钟和结束分钟。标题必须有非空白内容，保存时去掉首尾空白。任一参数非法时抛出 `IllegalArgumentException`。
- 两参数构造方法接收标题和开始分钟，默认时长 30 分钟。通过 `this(...)` 复用三参数入口的校验。默认时段也必须在当天结束。
- 所有字段使用 `private final`。提供 `getTitle()`、`getStartMinute()`、`getEndMinute()`、`getDurationMinutes()`，时长从起止分钟计算。

在 [MeetingSlotPractice.java](MeetingSlotPractice.java) 中运行验收。验证普通时段、当天结束边界、默认时长越界、负开始时间、零或负时长、空白或 null 标题。观察非法调用是否在构造阶段就抛出异常。
