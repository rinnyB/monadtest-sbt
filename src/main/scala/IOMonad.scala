class IOMonad[A](effectful: () => A) {

  def flatMap[B](f: A => IOMonad[B]): IOMonad[B] = IOMonad { () =>
    val a = effectful()
    f(a).run()
  }

  def run(): A = effectful()

}

object IOMonad {

  def apply[A](a: () => A): IOMonad[A] =
    new IOMonad(a)

}

@main def iofoo(): Unit = {

  val read = IOMonad(() => scala.io.StdIn.readLine())
  val writeBack = read.flatMap(readString =>
    IOMonad(() => println(s"You've said $readString"))
  )
  writeBack.run()

}
