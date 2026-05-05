package models;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DestilleringTest {


    @Test
    @Order(1)

    public void test_gyldigDato_true(){
        //Arrange
        Destillering d1 = new Destillering("12HJ21", LocalDate.of(2015,12,12),LocalDate.of(2018,12,12),12,60,"MB12","Evergreen","Slagelse destilleri");

        //act && assert
        assertTrue(d1.gyldigDato());
    }

    @Test
    public void test_gyldigDato_false(){
        //Arrange
        Destillering d1 = new Destillering("12HJ21", LocalDate.of(2020,12,12),LocalDate.of(2018,12,12),12,60,"MB12","Evergreen","Slagelse destilleri");

        //act && assert
        assertFalse(d1.gyldigDato());
    }

    @Test
    public void test_gyldigAlkoholprocent_minus1(){
        //Arrange
        Destillering d1 = new Destillering("12HJ21", LocalDate.of(2015,12,12),LocalDate.of(2018,12,12),12,-1,"MB12","Evergreen","Slagelse destilleri");

        //act && assert
        assertFalse(d1.gyldigAlkoholprocent());
    }

    @Test
    public void test_gyldigAlkoholprocent_0(){
        //Arrange
        Destillering d1 = new Destillering("12HJ21", LocalDate.of(2015,12,12),LocalDate.of(2018,12,12),12,0,"MB12","Evergreen","Slagelse destilleri");

        //act && assert
        assertTrue(d1.gyldigDato());
    }

    @Test
    public void test_gyldigAlkoholprocent_100(){
        //Arrange
        Destillering d1 = new Destillering("12HJ21", LocalDate.of(2015,12,12),LocalDate.of(2018,12,12),12,100,"MB12","Evergreen","Slagelse destilleri");

        //act && assert
        assertTrue(d1.gyldigAlkoholprocent());
    }
    @Test
    public void test_gyldigAlkoholprocent_101(){
        //Arrange
        Destillering d1 = new Destillering("12HJ21", LocalDate.of(2015,12,12),LocalDate.of(2018,12,12),12,101,"MB12","Evergreen","Slagelse destilleri");

        //act && assert
        assertFalse(d1.gyldigAlkoholprocent());
    }
}