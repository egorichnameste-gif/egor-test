package org.example.textReversal;
import org.example.TextReversal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TextReversalTest {
    private TextReversal reverse = new TextReversal();
@Test
    public void main_shouldReversString_ifContaisStingandNumbersandSpecialSymbol(){
        String result = TextReversal.reverse("J@va the be$t!123");
    Assertions.assertEquals("t@eb eht av$J!123", result);
    }
    @Test
    public void main_shouldReversEmptyString_ifContainNull() {
        String result = TextReversal.reverse("");
        Assertions.assertEquals("", result);
    }
    @Test
    public void main_shouldReversString_ifSingalLetter(){
        String result = TextReversal.reverse("a");
        Assertions.assertEquals("a", result);
    }
@Test
public void main_shouldReversString_ifLettersisEmpty(){
    String result = TextReversal.reverse("123 !@#");
    Assertions.assertEquals("123 !@#", result);
}
    @Test
    public void main_shouldReversString_ifStringhasonlyLeters(){
        String result = TextReversal.reverse("abcd");
        Assertions.assertEquals("dcba", result);
}
    @Test
    public void main_shouldReversString_ifNumbsandSpesialcharactersareinMiddleandattheadges(){
        String result = TextReversal.reverse("2!@va 3@/8 be$t!123");
        Assertions.assertEquals("2!@te 3@/8 ba$v!123", result);
    }
    @Test
    public void main_shouldReversString_ifLettersofDifferentRegisrers(){
        String result = TextReversal.reverse("@1!He34LlO!/");
        Assertions.assertEquals("@1!Ol34LeH!/", result);}
}
