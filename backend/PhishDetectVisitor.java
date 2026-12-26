// Generated from PhishDetect.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link PhishDetectParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface PhishDetectVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link PhishDetectParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(PhishDetectParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link PhishDetectParser#ruleDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRuleDefinition(PhishDetectParser.RuleDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PhishDetectParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondition(PhishDetectParser.ConditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PhishDetectParser#predicate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPredicate(PhishDetectParser.PredicateContext ctx);
	/**
	 * Visit a parse tree produced by {@link PhishDetectParser#field}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitField(PhishDetectParser.FieldContext ctx);
	/**
	 * Visit a parse tree produced by {@link PhishDetectParser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperator(PhishDetectParser.OperatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link PhishDetectParser#logicOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicOp(PhishDetectParser.LogicOpContext ctx);
}