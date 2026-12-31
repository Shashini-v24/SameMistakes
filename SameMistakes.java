package mapSet;
import java.util.*;

public class SameMistakes {
	

	int k=2;
	
//	Output: [["kavin","ravi"]]
	
//	public static List<List<String>> findCopiers(String[][] answerKey, String[][] answers, int k){
//
//		
//		
//		return null;
//		
//	}
	
	public static void main(String[] args) {
		
		int k=2;
		
		String[][] answerKey = {{"Q1","A"}, {"Q2","B"}, {"Q3","C"}};
		
		Map<String, String> answerKeyMap = new LinkedHashMap<>();
		
		for(int i=0; i<answerKey.length; i++) {
			String q = answerKey[i][0];
			String Originalans = answerKey[i][1];
			answerKeyMap.put(q, Originalans);
		}
		
		System.out.println("AnswerKey : " + answerKeyMap);
		
		
		String[][] answers = {{"ravi","Q1","B"},  {"ravi","Q2","C"},  {"ravi","Q3","C"},
				{"kavin","Q1","B"}, {"kavin","Q2","C"}, {"kavin","Q3","A"},
				{"meena","Q1","A"}, {"meena","Q2","C"}, {"meena","Q3","A"}};
		
		
		
		Map<String, Set<String>> mistakes = new LinkedHashMap<>();
		
		for (int i=0; i<answers.length; i++) {
			
			String name = answers[i][0];
			String ques = answers[i][1];
			String ans = answers[i][2];
			
			String expectedAns = answerKeyMap.get(ques);
			
//			System.out.println("ExpectedAns : " + expectedAns);
			
			if (!expectedAns.equals(ans)){
				
				if(!mistakes.containsKey(name)) {
					mistakes.put(name, new HashSet<>());
				}
				mistakes.get(name).add(ques + "-" + ans);

//				System.out.println("Wrong Ans : " + ans);
				
			}
		}
		
		System.out.println("Mistake wrong : " + mistakes);
		
		
	
//		List<List<String>> result = new ArrayList<>();
//		
//		Set<String> checked = new HashSet<>();
//		
//		Iterator<String> iterator1 = mistakes.keySet().iterator();
//		
//		while(iterator1.hasNext()) {
//			String name1 = iterator1.next();
//			checked.add(name1);
//			Set<String> personMistake1 = mistakes.get(name1);
//			
//			Iterator<String> iterator2 = mistakes.keySet().iterator();
//			
//			while(iterator2.hasNext()) {
//				String name2 = iterator2.next();
//			
//				if (!checked.contains(name2)){
//					Set<String> personMistake2 = mistakes.get(name2);
//					
//					Set<String> commonMistakes = new HashSet<>(personMistake1);
//					
//					commonMistakes.retainAll(personMistake2);
//					
//					
//					if (commonMistakes.size() >= k) {
//						List<String> names = new ArrayList<>();
//						names.add(name1);
//						names.add(name2);					
//						names.sort(null);
//						result.add(names);
//					}
//				}
//			}
//		}
		
		List<List<String>> result = new ArrayList<>();
		List<String> students = new ArrayList<>(mistakes.keySet());
		
		for (int i = 0; i < students.size(); i++) {
            for (int j = i + 1; j < students.size(); j++) {
                String name1 = students.get(i);
                String name2 = students.get(j);
        
                Set<String> commonMistakes = new HashSet<>(mistakes.get(name1));
                commonMistakes.retainAll(mistakes.get(name2));
                
                if (commonMistakes.size() >= k) {
                	List<String> names = new ArrayList<>();
					names.add(name1);
					names.add(name2);					
					names.sort(null);
					result.add(names);
                }
            }
        }
		
		
		
		System.out.println(result);
			
	}
}
