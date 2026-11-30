class Cashier {

    int n, d, pro[], pri[];
    int curr = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        
        this.n = n;
        this.d = discount;
        this.pro = products;
        this.pri = prices;
    }
    
    public double getBill(int[] product, int[] amount) {
        
        curr++;

        double ans = 0;
        for (int i=0; i<product.length; i++) {

            int id = product[i];

            int price = 0;
            for (int j=0; j<pro.length; j++) {

                if (pro[j] == id) {

                    price = pri[j];
                    break;
                }
            }

            ans += amount[i] * price;
        }

        if (curr % n == 0) {

            ans = ans * ((100 - d) / 100.0);
        }

        return ans;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */