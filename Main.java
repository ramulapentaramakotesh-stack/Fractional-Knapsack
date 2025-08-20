import java.util.Scanner;
class Item {
    int weight;
    int profit;
    int ratio;
    Item(int weight , int profit) {
        this.weight = weight;
        this.profit = profit;
        this.ratio = profit/weight;
    }
    
}

class Main {
    public void merge(Item object[], int low, int mid, int high) {
    int i = low, j = mid + 1, k = low;
    Item new_object[] = new Item[7];

    
    while (i <= mid && j <= high) {
        if (object[i].ratio > object[j].ratio) {
            new_object[k++] = new Item(object[i].weight ,object[i].profit );
            i++;
            
        } else {
            new_object[k++] = new Item(object[j].weight ,object[j].profit );
            j++;
        }
    }

   
    while (i <= mid) {
         new_object[k++] = new Item(object[i].weight ,object[i].profit );
         i++;
    }

    
    while (j <= high) {
       new_object[k++] = new Item(object[j].weight ,object[j].profit );
       j++;
    }

    
    for (i = low; i <= high; i++) {
        object[i] = new_object[i];
        
    }
   
}
   
   public   void merge_sort(Item object[], int low, int high) {
    int mid;
    if (low < high) {
        mid = (low + high) / 2;
        merge_sort(object, low, mid);
        merge_sort(object, mid + 1, high);
        merge(object, low, mid, high);
    }
}

    public static void main(String args[]) {
        Item object[] = new Item[7];
        
        object[0] = new Item(2,10);
        
        object[1] = new Item(3,5);
        
        object[2] = new Item(5,15);
        
        
        object[3] = new Item(7,7);
        
        
        object[4] = new Item(1,6);
        
        object[5] = new Item(4,18);
        
        
        object[6] = new Item(1,3);
        Main obj = new Main();
        obj.merge_sort(object,0,6);
       
       //Fractional Knapsack After Making The Ratio in Descending Order
       int max_weight,profit,required_weight;
       profit = 0;
       max_weight = 15;
       required_weight = 15;
       for(int i = 0; i<7;i++) {
           if(object[i].weight <= required_weight){
               profit = profit + object[i].profit;
               required_weight = required_weight - object[i].weight;
           }
           else {
               profit = profit + (object[i].ratio*required_weight);
           }
       }
       System.out.println("Optimal Solution = " + profit);
        
        
    }
}