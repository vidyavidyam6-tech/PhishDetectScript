// Generated from PhishDetect.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link PhishDetectParser}.
 */
public interface PhishDetectListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link PhishDetectParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(PhishDetectParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link PhishDetectParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(PhishDetectParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link PhishDetectParser#ruleDefinition}.
	 * @param ctx the parse tree
	 */
	void enterRuleDefinition(PhishDetectParser.RuleDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PhishDetectParser#ruleDefinition}.
	 * @param ctx the parse tree
	 */
	void exitRuleDefinition(PhishDetectParser.RuleDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PhishDetectParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterCondition(PhishDetectParser.ConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PhishDetectParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitCondition(PhishDetectParser.ConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PhishDetectParser#predicate}.
	 * @param ctx the parse tree
	 */
	void enterPredicate(PhishDetectParser.PredicateContext ctx);
	/**
	 * Exit a parse tree produced by {@link PhishDetectParser#predicate}.
	 * @param ctx the parse tree
	 */
	void exitPredicate(PhishDetectParser.PredicateContext ctx);
	/**
	 * Enter a parse tree produced by {@link PhishDetectParser#field}.
	 * @param ctx the parse tree
	 */
	void enterField(PhishDetectParser.FieldContext ctx);
	/**
	 * Exit a parse tree produced by {@link PhishDetectParser#field}.
	 * @param ctx the parse tree
	 */
	void exitField(PhishDetectParser.FieldContext ctx);
	/**
	 * Enter a parse tree produced by {@link PhishDetectParser#operator}.
	 * @param ctx the parse tree
	 */
	void enterOperator(PhishDetectParser.OperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link PhishDetectParser#operator}.
	 * @param ctx the parse tree
	 */
	void exitOperator(PhishDetectParser.OperatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link PhishDetectParser#logicOp}.
	 * @param ctx the parse tree
	 */
	void enterLogicOp(PhishDetectParser.LogicOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link PhishDetectParser#logicOp}.
	 * @param ctx the parse tree
	 */
	void exitLogicOp(PhishDetectParser.LogicOpContext ctx);
}