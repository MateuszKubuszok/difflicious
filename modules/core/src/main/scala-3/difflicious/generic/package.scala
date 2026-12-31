package difflicious.generic

import difflicious.{Differ, DifferGen, DifferDerivationMacros}
import difflicious.utils.TypeName
import hearth.{CrossMacro, CrossMacroBundle}

package object auto extends AutoDerivation

trait AutoDerivation extends DifferGen {

  @CrossMacro
  given autoDerivedDiffer[T]: Differ[T] = CrossMacroBundle[DifferDerivationMacros](_.deriveDeep[T])

  def fallback[T: TypeName]: Differ[T] = Differ.useEquals[T](_.toString)
}
