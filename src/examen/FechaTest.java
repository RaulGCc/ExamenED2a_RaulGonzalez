package examen;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FechaTest {
Fecha f1 = new Fecha();
	
	@Test
	void CP1() {
		boolean resultadoEsperado=f1.validarFecha(0, 0, 0);
		boolean resultadoObtenido=false;
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP2() {
		boolean resultadoEsperado=f1.validarFecha(0, 0, 1);
		boolean resultadoObtenido=false;
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP3() {
		boolean resultadoEsperado=f1.validarFecha(0, 1, 1);
		boolean resultadoObtenido=false;
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP4() {
		boolean resultadoEsperado=f1.validarFecha(1, 13, 1);
		boolean resultadoObtenido=false;
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP5() {
		boolean resultadoEsperado=f1.validarFecha(1, 11, 32);
		boolean resultadoObtenido=false;
		assertEquals(resultadoEsperado, resultadoObtenido);
	}

}
