from threading import Condition

class FizzBuzz(object):

    def __init__(self, n):
        self.n = n
        self.i = 1
        self.condition = Condition()

    def fizz(self, printFizz):
        while True:
            with self.condition:
                while self.i <= self.n and (
                    self.i % 3 != 0 or self.i % 5 == 0
                ):
                    self.condition.wait()

                if self.i > self.n:
                    self.condition.notify_all()
                    return

                printFizz()
                self.i += 1
                self.condition.notify_all()

    def buzz(self, printBuzz):
        while True:
            with self.condition:
                while self.i <= self.n and (
                    self.i % 5 != 0 or self.i % 3 == 0
                ):
                    self.condition.wait()

                if self.i > self.n:
                    self.condition.notify_all()
                    return

                printBuzz()
                self.i += 1
                self.condition.notify_all()

    def fizzbuzz(self, printFizzBuzz):
        while True:
            with self.condition:
                while self.i <= self.n and not (
                    self.i % 3 == 0 and self.i % 5 == 0
                ):
                    self.condition.wait()

                if self.i > self.n:
                    self.condition.notify_all()
                    return

                printFizzBuzz()
                self.i += 1
                self.condition.notify_all()

    def number(self, printNumber):
        while True:
            with self.condition:
                while self.i <= self.n and (
                    self.i % 3 == 0 or self.i % 5 == 0
                ):
                    self.condition.wait()

                if self.i > self.n:
                    self.condition.notify_all()
                    return

                printNumber(self.i)
                self.i += 1
                self.condition.notify_all()