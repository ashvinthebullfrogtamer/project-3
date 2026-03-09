import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GenericLinkedListTestStudent {
		@Test
	    public void testAddAndSize() {
	        GenericLinkedList<String> list = new GenericLinkedList<>();
	        list.addFirst("Middle");
	        list.addFirst("Front");
	        list.addLast("Back");
	        
	        assertEquals(3, list.size());
	        assertEquals("Front", list.get(0));
	        assertEquals("Back", list.get(2));
	    }

	    @Test
	    public void testRemoveLogic() {
	        GenericLinkedList<Integer> list = new GenericLinkedList<>();
	        list.addLast(10);
	        list.addLast(20);
	        list.remove(0); 
	        
	        assertEquals(1, list.size());
	        assertEquals(Integer.valueOf(20), list.get(0));
	    
	}

}
