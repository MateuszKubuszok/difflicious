package difflicious.generic

import difflicious.DifferGen
import difflicious.Differ
import difflicious.DifferDerivationMacros
import difflicious.utils.TypeName
import hearth.{CrossMacro, CrossMacroBundle}

package object auto extends AutoDerivation

trait AutoDerivation extends DifferGen {

  @CrossMacro
  implicit def autoDerivedDiffer[T]: Differ[T] = CrossMacroBundle[DifferDerivationMacros].whitebox(_.deriveDeep[T])

  def fallback[T: TypeName]: Differ[T] = Differ.useEquals[T](_.toString)
}
