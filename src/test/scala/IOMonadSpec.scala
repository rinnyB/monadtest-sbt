import org.scalatest.flatspec.AnyFlatSpec

class IOMonadSpec extends AnyFlatSpec {
    import IOMonadSpec._
    behavior of "IOMonad"

    it should "hold left identity" in {
        // Monad.unit(x).flatMap(f) = f(x)

        val l = new State()
        val r = new State()

        val f = (e: State) => IOMonad(() => e.incr())

        val left = IOMonad.apply(() => l).flatMap(f).run()
        val right = f(r).run()

        assert(l.internalState == r.internalState)
    }

    it should "hold right identity" in {
        // m.flatMap(Monad.unit) = m
        val state = new State()
        val io = IOMonad(() => state)
        val flatmapped = io.flatMap(s => IOMonad.apply(() => s))
        val left = io.run()
        val right = flatmapped.run()
        assert(left == right)
    }

    it should "hold associativity" in {
        // m.flatMap(f).flatMap(g) = m.flatMap(x => f(x).flatMap(g))

        val f = (e: State) => IOMonad(() => {e.incr(); e})
        val g = (e: State) => IOMonad(() => {e.mul2(); e})

        val leftState = new State()
        val rightState = new State()
        
        val lio = IOMonad(() => leftState)
        val rio = IOMonad(() => rightState)


        val left = lio.flatMap(f).flatMap(g)
        val right = rio.flatMap(r => f(r).flatMap(g))

        lio.run()
        rio.run()

        assert(leftState.internalState == rightState.internalState)

    }




}


object IOMonadSpec {
    class State() {
        var internalState = 0
        def incr() = {
            internalState += 1
        }
        def mul2() = {
            internalState *= 2
        }
    }
}