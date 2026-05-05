package models;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FadTest {

    @Test
    @Order(1)

    public void test_erFuld_under(){
        //Arrange
        Fad fad = new Fad(120,"12A","Tonelería Juan Pino","Bourbon",200);

        //act && assert
        assertFalse(fad.erFuld());
    }

    @Test
    public void test_erFuld_lig(){
        //Arrange
        Fad fad = new Fad(120,"12A","Tonelería Juan Pino","Bourbon",120);

        //act && assert
        assertTrue(fad.erFuld());
    }

    @Test
    public void test_erFuld_over(){
        //Arrange
        Fad fad = new Fad(200,"12A","Tonelería Juan Pino","Bourbon",120);

        //act && assert
        assertFalse(fad.erFuld());
    }

    @Test
    public void test_gyldigStoerrelse_minus1(){
        //Arrange
        Fad fad = new Fad(200,"12A","Tonelería Juan Pino","Bourbon",-1);

        //act && assert
        assertFalse(fad.gyldigStoerrelse());
    }

    @Test
    public void test_gyldigStoerrelse_0(){
        //Arrange
        Fad fad = new Fad(200,"12A","Tonelería Juan Pino","Bourbon",0);

        //act && assert
        assertFalse(fad.gyldigStoerrelse());
    }

    @Test
    public void test_gyldigStoerrelse_1(){
        //Arrange
        Fad fad = new Fad(200,"12A","Tonelería Juan Pino","Bourbon",1);

        //act && assert
        assertTrue(fad.gyldigStoerrelse());
    }
}