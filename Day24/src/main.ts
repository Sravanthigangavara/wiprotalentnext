interface Info {
  show(): string
}

class Person {
  constructor(public name: string) {}
}

class Student extends Person implements Info {
  constructor(public id: number, name: string, public marks: number) {
    super(name)
  }

  show(): string {
    return `${this.id} ${this.name} ${this.marks} ${this.grade()}`
  }

  grade(): string {
    if (this.marks >= 40) return 'Pass'
    return 'Fail'
  }
}

const a: Student[] = [new Student(1, 'Ravi', 80), new Student(2, 'Sita', 35)]

for (const s of a) console.log(s.show())
