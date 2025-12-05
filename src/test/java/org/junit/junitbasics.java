package org.junit;

public class junitbasics {

	@BeforeClass
	public static void beforeClass() {
		// TODO Auto-generated method stub
		System.out.println("Before Class");
	}
@AfterClass
public static void afterClass() {
	// TODO Auto-generated method stub
	System.out.println("Before Class");


	}
@Before
public void before() {
	// TODO Auto-generated method stub
	System.out.println("Before");
}
@After

public void after() {
	// TODO Auto-generated method stub
	System.out.println("After");
}
@Test
public void test2() {
	// TODO Auto-generated method stub
	System.out.println("test2");
}

@Test
public void test1() {
	// TODO Auto-generated method stub
	System.out.println("test1");
}

}
