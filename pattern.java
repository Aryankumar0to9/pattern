class pattern {
    public static void main(String[] args) {
        int n=5;
        pattern(n);
    }
    static void pattern(int n){
        for (int i=1; i<=n; i++){
            for (int j=i; j<=n;j++){
                System.out.print("X");
            }
            System.out.println();
        }
    }
}