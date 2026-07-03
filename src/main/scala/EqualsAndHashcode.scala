// equals 
    //
    // reflexive. ∀ a: a equals a == true
    // symmetric. ∀ a, b: a equals b == true <=> b equals a == true
    // transitive. ∀ a,b,c: a equals b && b equals c => a equals c
    
    // consistency
    // x equal y should always return true or false, if information used in `equals` is unchanged
    
    // ∀ x if x is not null: x equals null == false

// hashcode:
    // it should always return same value, if no info used in `equals` has changed
    // if objects are `equals` then hashcode should be same
    // 
    // objects that are NOT `equals` are NOT required to have distinct hashcode; they MAY have same hashcode,
    // but different hashcode for not equals objects improves HashTable performance (hashSet, etc.)

class Chicken (val age: Int, val name: String):
    override def equals(obj: Any): Boolean =
        obj match {
            case that: Chicken =>
                that.age == age && that.name == name
            case _ => false
        }

    override def hashCode(): Int = age * 31 + name.headOption.map(_.hashCode).getOrElse(0) // something-something 31


@main def chickens() = 
    val c1 = new Chicken(1, "Choco")
    val c2 = new Chicken(1, "Choco")
    println(c1.equals(c2))
