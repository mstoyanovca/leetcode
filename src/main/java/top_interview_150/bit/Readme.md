### String to Integer

#### Convert to primitive

```
int num = Integer.parseInt(str);
// it also takes a radix argument:
int binary = Integer.parseInt("1010", 2); // returns 10
int hex = Integer.parseInt("FF", 16); // returns 255
```

#### Convert to Integer

```
Integer.valueOf(str);
```

### Integer to String

```
int x = 123;
Integer.toString(x);  // "123"
Integer.toString(255, 16);  // "ff"
String.valueOf(x, 2);
```
