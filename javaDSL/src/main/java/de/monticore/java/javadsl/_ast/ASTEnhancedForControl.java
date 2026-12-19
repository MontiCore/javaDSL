/* (c) https://github.com/MontiCore/monticore */
package de.monticore.java.javadsl._ast;

import de.monticore.ast.Comment;

public class ASTEnhancedForControl extends ASTEnhancedForControlTOP {

  /**
   * JavaDSL overrides EnhancedForControl from MCCommonStatements and replaces its formalParameter
   * with an enhancedForControlFormalParameter. The generated deepClone delegates to the inherited
   * deepClone, which clones the (always absent) formalParameter and fails with a
   * NullPointerException. Hence, only the attributes of this production are cloned here.
   */
  @Override
  public ASTEnhancedForControl deepClone(ASTEnhancedForControl result) {
    result.set_SourcePositionStart(get_SourcePositionStart().clone());
    result.set_SourcePositionEnd(get_SourcePositionEnd().clone());
    for (Comment x : get_PreCommentList()) {
      result.get_PreCommentList().add(new Comment(x.getText()));
    }
    for (Comment x : get_PostCommentList()) {
      result.get_PostCommentList().add(new Comment(x.getText()));
    }
    result.setEnhancedForControlFormalParameter(getEnhancedForControlFormalParameter().deepClone());
    result.setExpression(getExpression().deepClone());
    return result;
  }
}
