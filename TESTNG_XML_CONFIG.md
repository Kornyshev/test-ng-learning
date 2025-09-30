`testng.xml` — это **конфигурационный файл TestNG**, в котором мы описываем:

* какие классы запускать,
* какие группы включать или исключать,
* параметры для тестов,
* режимы параллельного запуска и т.д.

Я собрал для тебя список самых частых конфигураций с короткими примерами.

---

## 🔹 1. Запуск всех тестов из конкретного класса

```xml
<suite name="Suite1">
    <test name="Calculator Tests">
        <classes>
            <class name="com.example.tests.CalculatorTest"/>
        </classes>
    </test>
</suite>
```

👉 Здесь запускается **только один класс** `CalculatorTest`.

---

## 🔹 2. Запуск нескольких классов сразу

```xml
<suite name="Suite2">
    <test name="Multiple Classes">
        <classes>
            <class name="com.example.tests.CalculatorTest"/>
            <class name="com.example.tests.AdvancedCalculatorTest"/>
        </classes>
    </test>
</suite>
```

👉 Можно указать несколько тестовых классов в одном `test`.

---

## 🔹 3. Запуск всех тестов из пакета

```xml
<suite name="Suite3">
    <test name="Package Run">
        <packages>
            <package name="com.example.tests"/>
        </packages>
    </test>
</suite>
```

👉 Выполнятся **все тесты в пакете** `com.example.tests`.

---

## 🔹 4. Работа с группами

```xml
<suite name="Suite4">
    <test name="Only Addition Tests">
        <groups>
            <run>
                <include name="addition"/>
            </run>
        </groups>
        <classes>
            <class name="com.example.tests.CalculatorTest"/>
        </classes>
    </test>
</suite>
```

👉 Запустятся только тесты с группой `addition`.
Можно делать `include` и `exclude`:

```xml
<include name="division"/>
<exclude name="subtraction"/>
```

---

## 🔹 5. Передача параметров в тесты

```xml
<suite name="Suite5">
    <parameter name="browser" value="chrome"/>
    <parameter name="env" value="qa"/>

    <test name="With Parameters">
        <classes>
            <class name="com.example.tests.ParameterizedTest"/>
        </classes>
    </test>
</suite>
```

В тесте можно их принять так:

```java
@Test
@Parameters({"browser", "env"})
public void testWithParams(String browser, String env) {
    System.out.println("Browser = " + browser);
    System.out.println("Environment = " + env);
}
```

---

## 🔹 6. Параллельный запуск

```xml
<suite name="Parallel Suite" parallel="classes" thread-count="2">
    <test name="Parallel Test">
        <classes>
            <class name="com.example.tests.CalculatorTest"/>
            <class name="com.example.tests.AdvancedCalculatorTest"/>
        </classes>
    </test>
</suite>
```

👉 Атрибуты:

* `parallel="methods"` → каждый тестовый метод в отдельном потоке
* `parallel="classes"` → каждый класс в отдельном потоке
* `parallel="tests"` → каждый `<test>` блок в отдельном потоке

`thread-count="2"` — сколько потоков одновременно.

---

## 🔹 7. Несколько `<test>` внутри одного `<suite>`

```xml
<suite name="Suite7">
    <test name="Smoke Tests">
        <groups>
            <run>
                <include name="smoke"/>
            </run>
        </groups>
        <classes>
            <class name="com.example.tests.CalculatorTest"/>
        </classes>
    </test>

    <test name="Regression Tests">
        <groups>
            <run>
                <include name="regression"/>
            </run>
        </groups>
        <classes>
            <class name="com.example.tests.AdvancedCalculatorTest"/>
        </classes>
    </test>
</suite>
```

👉 Один файл `testng.xml` может содержать **несколько наборов тестов**.

---

✅ Обычно на проекте делают:

* `smoke.xml` → только быстрые тесты (smoke group)
* `regression.xml` → полный набор (regression group)
* `full.xml` → все тесты

---
