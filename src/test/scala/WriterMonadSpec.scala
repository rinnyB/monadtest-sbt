import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers._

class WriterMonadSpec extends AnyFlatSpec {

    behavior of "WriterMonad"
    it should "hold left-identity" in {
        
        val x = 42
        val f = (i: Int) => WriterMonad(i, s"applied f to $i")

        // Monad.unit(x).flatMap(f) = f(x)

        val l = WriterMonad.apply(x).flatMap(f)
        val r = f (x)

        l.value shouldBe r.value
        l.log shouldBe r.log

    }

    it should "hold right-identity" in {
        
        val x = 42
        val m = WriterMonad.apply(x, s"applied m to $x")

        // m.flatMap(Monad.unit) = m

        val l = m.flatMap(WriterMonad.apply(_))
        val r = m

        l.value shouldBe r.value
        l.log shouldBe r.log

    }

    it should "hold associativity" in {
        
        val x = 42
        val m = WriterMonad.apply(x, s"applied m to $x")

        val f = (i: Int) => WriterMonad(i + 1, s"applied f to $i")
        val g = (i: Int) => WriterMonad(i * 2, s"applied g to $i")

        // m.flatMap(f).flatMap(g) = m.flatMap(x => f(x).flatMap(g))

        val l = m.flatMap(f).flatMap(g)
        val r = m.flatMap(x => f(x).flatMap(g))

        l.value shouldBe r.value
        l.log shouldBe r.log

    }
    
  
}
