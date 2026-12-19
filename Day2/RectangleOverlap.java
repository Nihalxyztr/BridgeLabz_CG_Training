import java.util.Scanner;

/**
 * RectangleOverlap
 * 8. Warehouse Four-Corner Overlap Rectangle Checker
Scenario
At MegaBay Storage, floor planner Sanjay verifies whether two reserved rectangular floor zones overlap on the ground map. Zone 1 spans bottom-left (0,0) to top-right (5,5), while Zone 2 spans (3,3) to (8,8). Two rectangles fail to overlap only when one sits completely left, right, above, or below the other.
Check both zones and also report the overlapping area in square meters if they collide.
Overlap Area: Compute overlap width = min(x2, x4) - max(x1, x3) and height = min(y2, y4) - max(y1, y3).
Verdict: Overlap exists when width > 0 AND height > 0.
Problem Requirement
Detect whether two axis-aligned rectangles overlap and compute the overlap area.
Sample Input


Zone 1: (0,0) to (5,5) | Zone 2: (3,3) to (8,8)
Sample Output


Zones Overlap: Yes | Overlap Area: 4 sq.m
 */
public class RectangleOverlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter x1 x2 y1 y2");
        int x1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y1=sc.nextInt();
        int y2=sc.nextInt();

        System.out.println("Enter x3 x4 y3 y4");
        int x3 = sc.nextInt();
        int x4= sc.nextInt();
        int y3=sc.nextInt();
        int y4=sc.nextInt();

        int OverlapWidth= Math.min(x2,x4)-Math.max(x1,x3);
        int OverlapHeight=Math.min(y2,y4)- Math.max(y1,y3);

        if(OverlapWidth>0 && OverlapHeight>0){
            int Area= OverlapHeight*OverlapHeight;
            System.out.println("Zones Overlap : Yes || Overlap Area : "+Area+" sq.m");
        }
        else{
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m.");
        }
        sc.close();
    }
    
}