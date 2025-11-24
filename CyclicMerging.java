import java.util.*;
import java.util.Map.*;
public class CyclicMerging{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            Map<Integer,Integer> map = new HashMap<>();
            ArrayList<Integer> lst = new ArrayList<>();
            boolean[] arr = new boolean[n];
            for(int i =0; i<n; i++){
                int curr = sc.nextInt();
                lst.add(curr);
                map.put(i, curr);
            }
            List<Map.Entry<Integer, Integer>> sortedList = new LinkedList<>(map.entrySet());
            sortedList.sort(Comparator.comparing(Map.Entry::getValue));   
            long cost = 0;
            int count = 0;
            while(count < lst.size()-1){
                int min = sortedList.remove(0).getKey();
                int high = min+1;
                int low = min-1;
                if(high>=lst.size()){high=0;}
                if(low<0){low = lst.size()-1;}
                while(arr[high]){
                    high++;
                    if(high>=lst.size()){high=0;}
                }
                while(arr[low]){
                    low--;
                    if(low<0){low = lst.size()-1;}
                }
                cost+=Math.min(lst.get(high),lst.get(low));
                arr[min] = true;
                count++;
            }
            System.out.println(cost);
        }
    }
}
