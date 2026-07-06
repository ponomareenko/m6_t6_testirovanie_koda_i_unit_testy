public class CustomsService {
    public static final int ST_PO_WEIGHT = 100;

    public int calculateCustoms(int price, int weight) {
        return (price / 100) + (weight * ST_PO_WEIGHT);
    }
}