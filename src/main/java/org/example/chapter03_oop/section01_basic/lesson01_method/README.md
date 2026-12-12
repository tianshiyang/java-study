# 3.1.1 方法

[廖雪峰 Java 教程原文](https://liaoxuefeng.com/books/java/oop/basic/method/index.html)

## 在 IDEA 里运行取票示例

票盒里一开始有 3 张票。每次取票都要说明想取几张。打开 [TicketBoxDemo.java](TicketBoxDemo.java)，按聊天中的完整示例手写，再点 `Main` 左侧的绿色三角运行。

```text
true
1
false
1
```

### 跟着第一行走进方法

```java
TicketBox box = new TicketBox();
System.out.println(box.takeTickets(2));
```

`new TicketBox()` 创建一个票盒。因为类里写了 `private int remaining = 3;`，这个新盒子里的余票数从 3 开始。变量 `box` 让我们可以访问它。Java 执行第二行时，先执行括号里的 `box.takeTickets(2)`，再把结果交给 `println`。

```java
public boolean takeTickets(int amount) {
    if (amount <= 0 || amount > this.remaining) {
        return false;
    }
    this.remaining -= amount;
    return true;
}
```

- `public` 让示例的 `Main` 可以调用这个方法。
- `boolean` 说明这个方法交回一个 `true` 或 `false`。
- `int amount` 是形参。调用时写的 `2` 是实参。方法开始运行时，`amount` 里就是 2。
- `this` 指向这次调用的那个票盒，所以 `this.remaining` 读写的是 `box` 所指票盒的余票。

| 调用 | 进入方法时的余票 | 经过的语句 | 返回值 | 调用后的余票 |
| --- | --- | --- | --- | --- |
| 第一次 `box.takeTickets(2)` | 3 | 2 大于 0，且够取。执行 `this.remaining -= amount`，把 3 改成 1。 | `true` | 1 |
| 第二次 `box.takeTickets(2)` | 1 | 只剩 1 张，进入 `if`。遇到 `return false;` 就退出方法。 | `false` | 1 |

`getRemaining()` 负责读余票，把结果交给调用它的代码。打印由 `Main` 负责。后端网页和后台任务也可以调用取票方法，再各自决定怎样使用结果。成功取票会扣掉指定张数，失败时余票原样保留，这就是取票方法的**契约**，也就是它每次调用时对调用方的承诺。

### 改一行，看看谁能动余票

可以在 `Main` 最后一行临时写下 `box.remaining = -1;`。IDEA 会报字段是 `private`。删掉这行后试一下 `box.takeTickets(-1)`，观察它的返回值和取票之后的余票。字段设为 `private`，加上方法内的检查，两个地方一起把「余票不能小于 0」这条规则守住。规则增长后，可以把判断提取成类内部的 `private` 方法。

再试一次 `TicketBox another = new TicketBox();`，打印 `another.getRemaining()`。它会得到 3。每个盒子有自己的 `remaining`，哪一个对象收到调用，方法体里的 `this` 就指向哪一个。字段与参数重名时，可以通过 `this.字段名` 明确读写对象字段。

## 用两次调用看懂参数怎么传

把下面两个方法临时加到 `TicketBoxDemo` 中，与 `Main` 并列。这里用 `static` 让它们能从 `Main` 直接调用。 `void` 表示方法执行完没有值交回给调用方。

```java
private static void changeNumber(int number) {
    number = 9;
}

private static void changeFirst(int[] numbers) {
    numbers[0] = 9;
}
```

在 `Main` 的最后加上这几行观察结果，试完可以删掉。

```java
int value = 3;
int[] values = {3};
changeNumber(value);
changeFirst(values);
System.out.println(value);     // 3
System.out.println(values[0]); // 9
```

两次调用都在复制值。第一次把数字 3 复制给 `number`，修改 `number` 只会改方法里的那份数字。第二次复制的是数组的**引用**，可以理解为用来找到那个数组的值。

```text
main 里的 values   ──┐
                     ├──→ 同一个数组 [3]，被改成 [9]
方法里的 numbers    ──┘
```

如果把 `numbers[0] = 9;` 改成 `numbers = new int[]{9};`，再完整运行，最后一行会打印 3。此时方法里的 `numbers` 换成了另一个数组的引用，`values` 还指向原来的数组。业务对象将内部数组直接交给调用方时，对方也可以通过同一个引用改数组元素。需要独立数据时可以交出一个数组副本。

## 可变参数接收几个数

```java
private static int count(int... values) {
    return values.length;
}
```

把它也临时放进示例类里，从 `Main` 打印 `count(10, 20)` 和 `count()`。前者收到两个元素的数组并返回 2，后者收到空数组并返回 0。已有的 `int[]` 也可以直接传。可变参数只能有一个，并放在最后。原文说可变参数可以避免 `null`，这个说法适用于省略参数的情况。显式调用 `count((int[]) null)` 仍能编译，执行 `values.length` 时会报 `NullPointerException`。

## 进阶练习 · 批量替换考试成绩

用 [StudentScore.java](StudentScore.java) 保存一个学生的多次考试成绩，初始为空。每次录入提交整批成绩，分数范围为 0 到 100，60 分及格。

| 方法 | 调用方可以依赖的行为 |
| --- | --- |
| `boolean replaceScores(int... scores)` | 全部合法时按输入顺序替换整批并返回 `true`。任一项非法或传入 `null` 时返回 `false`，原成绩完整保留。空参数表示清空，返回 `true`。 |
| `int[] getScores()` | 按录入顺序返回当前成绩。修改返回数组或录入时传入的数组，都不能改变对象已经保存的成绩。 |
| `int getPassingCount()` | 根据当前成绩返回及格次数。 |

在 [ScorePractice.java](ScorePractice.java) 里自己写一个 `Main`，使用同一个学生对象验收。

1. 提交数组 `{0, 59, 60, 100}`，返回 `true`，及格两次。
2. 分别提交 `80, -1`、`80, 101` 和 `(int[]) null`。三次都返回 `false`，原来的四个成绩仍然存在。
3. 修改第 1 步传入的数组，再修改 `getScores()` 返回的数组。每次修改后，重新查询仍得到最初录入的四个成绩。
4. 调用 `replaceScores()`，返回 `true`，重新查询得到空数组和零次及格。
