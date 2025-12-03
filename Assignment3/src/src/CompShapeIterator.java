package src;

import java.util.Stack; 

public class CompShapeIterator {
	private CompShape compShape; 
	private Stack<AbstractShape> stack = new Stack<>(); 
	
	public CompShapeIterator(CompShape shape) {
		compShape = shape;
		stack.push(compShape); 
		
	}
	
	public void first() {
		stack.clear();
		stack.push(compShape); 
	}
	
	public void next() {
		if (isDone()) {
			return; 
		}
		AbstractShape current = stack.pop(); 
		if (!current.getMarked()) {
			current.setMarked(true);
			if (current instanceof CompShape) {
				for (CollisionDetector cd : ((CompShape) current).getChildren()) {
					stack.push((AbstractShape) cd);
				}
			}
			return; 
		}
		next(); 
	}
	
	public boolean isDone() {
		return stack.isEmpty(); 
	}
	
	public AbstractShape getCurrentShape() {
		return stack.peek(); 
	}
}
