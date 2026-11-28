package tal;

import java.io.*;
import static tal.Token.Type.*;

/**
 * Analizador léxico implementado mediante un
 * autómata finito determinista.
 * <p>Cada estado del autómata se implementa con un objeto Runnable.
 */
public class AFD extends ALex
{
/**
 * Construye el autómata.
 * @param fichero Fichero de texto que se debe analizar.
 * @throws IOException .
 */
public AFD(String fichero) throws IOException
{
    super(fichero);
    setStart(this::inicio);
}

private void inicio()
{
    if(isDigitChar())
        state(this::intval);
    else if(isChar('e'))
    	state(this::elseEnd);
    //nuevas modificaciones 
    else if(isChar('i'))
    	state(this::ifInteger);
    else if(isIdCharStart())
    	state(this::id);
    else if(isChar('!'))
    	state(this::neg);
    else if(isSpaceChar())
        restart();
    else if(isEofChar())
        token(EOF);
    else
        error();
}

//tengo que  returnear los tokens (en mayusucula)
//haciendo uso de estados como los automatas finitos deterministas
//en el caso del while else, ... tengo que corroborar letra por leetra? 


private void intval()
{
    if(isDigitChar())
        state(this::intval);
    else if(isIdChar())
        error();
    else
        token(INTVAL);
}

private void elseEnd()
{
	if(isChar('n'))
		state(this::end1);
	else if(isChar('l'))
		state(this::else1);
	else if(isIdChar())
		state(this::id);
	else
		token(ID);
}

private void end1()
{
	if(isChar('d'))
		state(this::end2);
	else if(isIdChar())
		state(this::id);
	else
		token(ID);
}

//Finalmente END
private void end2()
{
	if(isIdChar())
		state(this::id);
	else
		token(END);
}

private void else1()
{
	if(isChar('s'))
		state(this::else2);
	else if (isIdChar())
		state(this::id);
	else
		token(ID);
}

private void else2() {
	if(isChar('e'))
		state(this::else3);
	else if (isIdChar())
		state(this::id);
	else 
		token(ID);
}

//Finalmente ELSE 
private void else3() {
	if (isIdChar())
		state(this::id);
	else 
		token(ELSE);
}

//inicio de IF e INTEGER
private void ifInteger() {
	if (isChar('f'))
		state(this::ifEnd);
	else if (isChar('n'))
		state(this::integer1);
	else if (isIdChar())
		state(this::id);
	else 
		token(ID);
}

private void ifEnd() {
	if(isIdChar())
		state(this :: id);
	else 
		token(IF);
}
private void integer1() {
	if(isChar('t'))
		state(this::integer2);
	else if (isIdChar())
		state (this::id);
	else 
		token(ID);
}

private void integer2() {
	if(isChar('e'))
		state(this::integer3);
	else if (isIdChar())
		state (this::id);
	else 
		token(ID);
}

private void integer3() {
	if(isChar('g'))
		state(this::integer4);
	else if (isIdChar())
		state (this::id);
	else 
		token(ID);
}

private void integer4() {
	if(isChar('e'))
		state(this::integer5);
	else if (isIdChar())
		state (this::id);
	else 
		token(ID);
}
private void integer5() {
	if(isChar('r'))
		state(this::integerEnd);
	else if (isIdChar())
		state (this::id);
	else 
		token(ID);
}

private void integerEnd() {
	if(isIdChar())
		state(this::id);
	else
		token(INTEGER);
}

private void id()
{
	if(isIdChar())
		state(this::id);
	else
		token(ID);
}

private void neg()
{
	token(NEG);
}

} // AFD
