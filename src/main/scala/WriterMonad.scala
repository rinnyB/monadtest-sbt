case class WriterMonad[A](val value: A, val log: String) {

    def flatMap[B](f: A => WriterMonad[B]): WriterMonad[B] = {
        val b = f(value)
        val newLog = if this.log.isEmpty then b.log else this.log + "\n" + b.log
        new WriterMonad(b.value, newLog)
    }

}

object WriterMonad {
    def apply[A](value: A, log: String = ""): WriterMonad[A] =
        new WriterMonad(value, log)
}

@main def foo(): Unit = {

    def root(x: Double) = new WriterMonad(math.sqrt(x), s"square root of $x")
    def addOne(x: Double) = new WriterMonad(x + 1, s"added one to $x")
    def half(x: Double) = new WriterMonad(x / 2, s"took half of $x")


    val monad = WriterMonad.apply(9.0, "")

    val computed = monad.flatMap(root).flatMap(addOne).flatMap(half)
    println(computed.log)
}
