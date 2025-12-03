package src;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class A2Test {

	@Test
	void testPointIntersectPoint() {
		// Create instances of Point
		Point p1 = new Point(2, 3);
		Point p2 = new Point(2, 3); 
		Point p3 = new Point(); 
		
		// Asserting expected results
		assertEquals(true, p1.intersect(p2), "p1 intersects p2"); 
		assertEquals(true, p2.intersect(p1), "p2 intersects p1");

		assertEquals(false, p2.intersect(p3), "p1 intersects p3"); 
		assertEquals(false, p3.intersect(p2), "p3 intersects p1");	
	}
	
	@Test
	void testPointIntersectLine() {
		// Create instances of Point
		Point p1 = new Point(1, 1);
		Point p2 = new Point(3, 3);
		Point p3 = new Point(2, 2); 
		Point p4 = new Point();
		
		// Create instance of LineSeg
		LineSeg ls1 = new LineSeg(p1, p2); 
				
		// Asserting expected results
		assertEquals(true, p1.intersect(ls1), "p1 intersects ls1"); 
		assertEquals(true, ls1.intersect(p1), "ls1 intersects p1");
		
		assertEquals(true, p2.intersect(ls1), "p2 intersects ls1"); 
		assertEquals(true, ls1.intersect(p2), "ls1 intersects p2");

		assertEquals(true, p3.intersect(ls1), "p3 intersects ls1"); 
		assertEquals(true, ls1.intersect(p3), "ls1 intersects p3");
		
		assertEquals(false, p4.intersect(ls1), "p4 intersects ls1"); 
		assertEquals(false, ls1.intersect(p4), "ls1 intersects p4");
	}

	@Test
	void testPointInterestCircle() {
		// Create instances of Point
		Point p1 = new Point(2, 1); 
		Point p2 = new Point(2, 2);
		Point p3 = new Point(3, 3); 
		
		// Create instance of Circle
		Circle c1 = new Circle(p2, 1); 
		
		// Asserting expected results
		assertEquals(true, p1.intersect(c1), "p1 intersects c1"); 
		assertEquals(true, c1.intersect(p1), "c1 intersects p1");
		
		assertEquals(true, p2.intersect(c1), "p2 intersects c1"); 
		assertEquals(true, c1.intersect(p2), "c1 intersects p2");
		
		assertEquals(false, p3.intersect(c1), "p3 intersects c1"); 
		assertEquals(false, c1.intersect(p3), "c1 intersects p3");
	}
	
	@Test
	void testPointIntersectRectangle() {
		// Create instances of Point
		Point p1 = new Point(1, 1); 
		Point p2 = new Point(1, 3);
		Point p3 = new Point(4, 1);
		Point p4 = new Point(4, 3);
		Point p5 = new Point(2, 2);
		Point p6 = new Point();
		Point p7 = new Point(1, 2); 
		
		// Create instance of Rectangle
		Rectangle r1 = new Rectangle(p2, p4, p1, p3); 
		
		// Asserting expected results
		assertEquals(true, p5.intersect(r1), "p5 intersects r1");
		assertEquals(true, r1.intersect(p5), "p5 intersects r1");
		
		assertEquals(false, p6.intersect(r1), "p6 does not intersect r1");
		assertEquals(false, r1.intersect(p6), "p6 does not intersect r1");
		
		assertEquals(true, p1.intersect(r1), "p1 intersects r1 (corner condition)");
		assertEquals(true, r1.intersect(p1), "p1 intersects r1 (corner condition)");
		
		assertEquals(true, p7.intersect(r1), "p7 intersects r1 (edge condition)");
		assertEquals(true, r1.intersect(p7), "p7 intersects r1 (edge condition)");
	}
	
	@Test
	void testLineSegIntersectLineSeg() {
		// Create instances of LineSeg
		LineSeg ls1 = new LineSeg(new Point(0, 0), new Point(2, 2)); 
		LineSeg ls2 = new LineSeg(new Point(0, 2), new Point(2, 0)); 
		LineSeg ls3 = new LineSeg(new Point(2, 2), new Point(4, 0)); 
		LineSeg ls4 = new LineSeg(new Point(1, 1), new Point(3, -1));
		LineSeg ls5 = new LineSeg(new Point(3, -2), new Point(1, 0)); 
		LineSeg ls6 = new LineSeg(new Point(0, 1), new Point(2, 1)); 
		LineSeg ls7 = new LineSeg(new Point(1, 1), new Point(3, 1)); 
		LineSeg ls8 = new LineSeg(new Point(3, 1), new Point(5, 1));
		LineSeg ls9 = new LineSeg(new Point(0, 1), new Point(2, 1)); 
		LineSeg ls10 = new LineSeg(new Point(0, 0), new Point(2, 0)); 
		
		// Asserting expected results
		
		assertEquals(true, ls1.intersect(ls2), "ls1 intersects ls2"); 
		assertEquals(true, ls2.intersect(ls1), "ls2 intersects ls1"); 

		assertEquals(true, ls1.intersect(ls3), "ls1 intersects ls3"); 
		assertEquals(true, ls3.intersect(ls1), "ls3 intersects ls1");
		
		assertEquals(true, ls1.intersect(ls4), "ls1 intersects ls4"); 
		assertEquals(true, ls4.intersect(ls1), "ls4 intersects ls1");
		
		assertEquals(false, ls1.intersect(ls5), "ls1 does not intersect ls5"); 
		assertEquals(false, ls5.intersect(ls1), "ls5 does not intersect ls1");
		
		assertEquals(true, ls6.intersect(ls7), "ls6 intersects ls7"); 
		assertEquals(true, ls7.intersect(ls6), "ls7 intersects ls6");
		
		assertEquals(false, ls6.intersect(ls8), "ls6 does not intersect ls8"); 
		assertEquals(false, ls8.intersect(ls6), "ls8 does not intersect ls6");
		
		assertEquals(true, ls6.intersect(ls9), "ls6 intersects ls9"); 
		assertEquals(true, ls9.intersect(ls6), "ls9 intersects ls6");
		
		assertEquals(false, ls6.intersect(ls10), "ls6 does not intersect ls10"); 
		assertEquals(false, ls10.intersect(ls6), "ls10 does not intersect ls6");
	}

	@Test
	void testLineSegIntersectCircle() {
		Circle c1 = new Circle(new Point(2, 2), 2);
		
		LineSeg ls1 = new LineSeg(new Point(), new Point(2, 2));
		LineSeg ls2 = new LineSeg(new Point(1, 1), new Point(3, 3));
		LineSeg ls3 = new LineSeg(new Point(), new Point(4, 4));
		LineSeg ls4 = new LineSeg(new Point(0, 4), new Point(4, 4)); 
		LineSeg ls5 = new LineSeg(new Point(-2, 2), new Point(2, 6)); 
		LineSeg ls6 = new LineSeg(new Point(-4, -4), new Point());
		
		assertEquals(true, c1.intersect(ls1), "c1 intersects ls1"); 
		assertEquals(true, ls1.intersect(c1), "ls1 intersects c1"); 
		
		assertEquals(true, c1.intersect(ls2), "c1 intersects ls2"); 
		assertEquals(true, ls2.intersect(c1), "ls2 intersects c1");
		
		/* FAIL */		
		assertEquals(true, c1.intersect(ls3), "c1 intersects ls3"); 
		assertEquals(true, ls3.intersect(c1), "ls3 intersects c1");
		
		/* FAIL */
		assertEquals(true, c1.intersect(ls4), "c1 intersects ls4"); 
		assertEquals(true, ls4.intersect(c1), "ls4 intersects c1");
		
		assertEquals(false, c1.intersect(ls5), "c1 does not intersect ls5"); 
		assertEquals(false, ls5.intersect(c1), "ls5 does not intersect c1");
		
		assertEquals(false, c1.intersect(ls6), "c1 does not intersect ls6"); 
		assertEquals(false, ls6.intersect(c1), "ls5 does not intersect c1");
	}
	
	@Test
	void lineSegIntersectRectangle() {
		Rectangle r1 = new Rectangle(new Point(0, 3), new Point(4, 3), new Point(0, 0), new Point(4, 0)); 
		
		LineSeg ls1 = new LineSeg(new Point(-1, 2), new Point(1, 4));
		LineSeg ls2 = new LineSeg(new Point(-1, 0), new Point(3, 4));
		LineSeg ls3 = new LineSeg(new Point(2, 1), new Point(5, 4));
		LineSeg ls4 = new LineSeg(new Point(1, 1), new Point(3, 2)); 
		LineSeg ls5 = new LineSeg(new Point(0, 0), new Point(4, 0)); 
		LineSeg ls6 = new LineSeg(new Point(0, 3), new Point(0, 0));

		LineSeg ls7 = new LineSeg(new Point(0, -1), new Point(4, -1)); 
		LineSeg ls8 = new LineSeg(new Point(-1, 3), new Point(-1, 0));
		LineSeg ls9 = new LineSeg(new Point(-2, 2), new Point(2, 6)); 
		LineSeg ls10 = new LineSeg(new Point(5, 2), new Point(8, 2)); 
		LineSeg ls11 = new LineSeg(new Point(2, 4), new Point(2, 6)); 
		
		assertEquals(true, r1.intersect(ls1), "r1 intersects ls1"); 
		assertEquals(true, ls1.intersect(r1), "ls1 intersects r1"); 
		
		assertEquals(true, r1.intersect(ls2), "r1 intersects ls2"); 
		assertEquals(true, ls2.intersect(r1), "ls2 intersects r1"); 
		
		assertEquals(true, r1.intersect(ls3), "r1 intersects ls3"); 
		assertEquals(true, ls3.intersect(r1), "ls3 intersects r1"); 
		
		assertEquals(true, r1.intersect(ls4), "r1 intersects ls4"); 
		assertEquals(true, ls4.intersect(r1), "ls4 intersects r1"); 
		
		assertEquals(true, r1.intersect(ls5), "r1 intersects ls5"); 
		assertEquals(true, ls5.intersect(r1), "ls5 intersects r1"); 
		
		assertEquals(true, r1.intersect(ls6), "r1 intersects ls6"); 
		assertEquals(true, ls6.intersect(r1), "ls6 intersects r1"); 
		
		assertEquals(false, r1.intersect(ls7), "r1 does not intersect ls7"); 
		assertEquals(false, ls7.intersect(r1), "ls7 does not intersect r1");
		
		/* FAIL */
		assertEquals(false, r1.intersect(ls8), "r1 does not intersect ls8"); 
		assertEquals(false, ls8.intersect(r1), "ls8 does not intersect r1");
		
		assertEquals(false, r1.intersect(ls9), "r1 does not intersect ls9"); 
		assertEquals(false, ls9.intersect(r1), "ls9 does not intersect r1");
		
		assertEquals(false, r1.intersect(ls10), "r1 does not intersect ls10"); 
		assertEquals(false, ls10.intersect(r1), "ls10 does not intersect r1");
		
		assertEquals(false, r1.intersect(ls11), "r1 does not intersect ls11"); 
		assertEquals(false, ls11.intersect(r1), "ls11 does not intersect r1");
	}
	
	@Test
	void circleIntersectCircle() {
		Circle c1 = new Circle(new Point(2, 2), 2); 
		Circle c2 = new Circle(new Point(-2, 2), 2); 
		Circle c3 = new Circle(new Point(-1, 2), 2); 
		Circle c4 = new Circle(new Point(-3, 2), 2);
		Circle c5 = new Circle(new Point(2, 2), 1); 
		
		assertEquals(true, c1.intersect(c2), "c1 intersects c2"); 
		assertEquals(true, c2.intersect(c1), "c2 intersects c1"); 
		
		assertEquals(true, c1.intersect(c3), "c1 intersects c3"); 
		assertEquals(true, c3.intersect(c1), "c3 intersects c1"); 
		
		assertEquals(false, c1.intersect(c4), "c1 does not intersect c4"); 
		assertEquals(false, c4.intersect(c1), "c4 does not intersect c1"); 
		
		assertEquals(true, c1.intersect(c5), "c1 intersects c5"); 
		assertEquals(true, c5.intersect(c1), "c5 intersects c1"); 
	}
	
	@Test
	void circleIntersectRectangle() {
		Circle c1 = new Circle(new Point(2, 2), 2); 

		Rectangle r1 = new Rectangle(new Point(1, 3), new Point(3, 3), new Point(1, 1), new Point(3, 1)); 
		Rectangle r2 = new Rectangle(new Point(-1, 5), new Point(5, 5), new Point(-1, -1), new Point(5, -1));
		Rectangle r3 = new Rectangle(new Point(-4, 4), new Point(0, 4), new Point(-4, 0), new Point(-0, 0));
		Rectangle r4 = new Rectangle(new Point(-2, 2), new Point(0, 2), new Point(-2, 0), new Point(0, 0));
		Rectangle r5 = new Rectangle(new Point(-2, 3), new Point(2, 3), new Point(-2, 1), new Point(2, 1));
		Rectangle r6 = new Rectangle(new Point(-2, 6), new Point(2, 6), new Point(-2, 2), new Point(2, 2));
		Rectangle r7 = new Rectangle(new Point(-6, 4), new Point(-2, 4), new Point(-6, 0), new Point(-2, 0));
		
		assertEquals(true, c1.intersect(r1), "c1 intersects r1"); 
		assertEquals(true, r1.intersect(c1), "r1 intersects c1"); 		
		
		/* FAIL */
		assertEquals(true, c1.intersect(r2), "c1 intersects r2"); 
		assertEquals(true, r2.intersect(c1), "r2 intersects c1"); 
		
		/* FAIL */
		assertEquals(true, c1.intersect(r3), "c1 intersects r3"); 
		assertEquals(true, r3.intersect(c1), "r3 intersects c1"); 
		
		assertEquals(true, c1.intersect(r4), "c1 intersects r4"); 
		assertEquals(true, r4.intersect(c1), "r4 intersects c1"); 
		
		assertEquals(true, c1.intersect(r5), "c1 intersects r5"); 
		assertEquals(true, r5.intersect(c1), "r5 intersects c1"); 
		
		assertEquals(true, c1.intersect(r6), "c1 intersects r6"); 
		assertEquals(true, r6.intersect(c1), "r6 intersects c1"); 
		
		/* FAIL */
		assertEquals(false, c1.intersect(r7), "c1 does not intersect r7"); 
		assertEquals(false, r7.intersect(c1), "r7 does not intersect c1"); 
	}
	
	@Test 
	void rectangleIntersectRectangle() {		
		Rectangle r1 = new Rectangle(new Point(0, 4), new Point(4, 4), new Point(0, 0), new Point(4, 0)); 
		Rectangle r2 = new Rectangle(new Point(-2, 3), new Point(0, 3), new Point(-2, 1), new Point(0, 1)); 
		Rectangle r3 = new Rectangle(new Point(-2, 6), new Point(0, 6), new Point(-2, 4), new Point(0, 4));
		Rectangle r4 = new Rectangle(new Point(1, 6), new Point(3, 6), new Point(1, 4), new Point(3, 4)); 
		Rectangle r5 = new Rectangle(new Point(1, 3), new Point(3, 3), new Point(1, 1), new Point(3, 1)); 
		Rectangle r6 = new Rectangle(new Point(-2, 6), new Point(2, 6), new Point(-2, 2), new Point(2, 2));
		Rectangle r7= new Rectangle(new Point(1, 5), new Point(3, 5), new Point(1, 3), new Point(3, 3));
		Rectangle r8 = new Rectangle(new Point(-6, 6), new Point(-2, 6), new Point(-6, 2), new Point(-2, 2)); 
		
		assertEquals(true, r1.intersect(r2), "r1 intersects r2"); 
		assertEquals(true, r2.intersect(r1), "r2 intersects r1"); 
		
		assertEquals(true, r1.intersect(r3), "r1 intersects r3"); 
		assertEquals(true, r3.intersect(r1), "r3 intersects r1"); 
		
		assertEquals(true, r1.intersect(r4), "r1 intersects r4"); 
		assertEquals(true, r4.intersect(r1), "r4 intersects r1"); 
		
		assertEquals(true, r1.intersect(r5), "r1 intersects r5"); 
		assertEquals(true, r5.intersect(r1), "r5 intersects r1"); 
		
		assertEquals(true, r1.intersect(r6), "r1 intersects r6"); 
		assertEquals(true, r6.intersect(r1), "r6 intersects r1"); 
		
		assertEquals(true, r1.intersect(r7), "r1 intersects r7"); 
		assertEquals(true, r7.intersect(r1), "r7 intersects r1"); 
		
		assertEquals(false, r1.intersect(r8), "r1 does not intersect r8"); 
		assertEquals(false, r8.intersect(r1), "r8 does not intersect r1"); 
	}
}
