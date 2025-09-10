interface Calculator {
  add(a: number, b: number): number;
}

class SimpleCalculator implements Calculator {
  add(a: number, b: number): number {
    return a + b;
  }
}

const calc = new SimpleCalculator();
console.log(calc.add(5, 7)); // Output: 12
