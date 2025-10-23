package Array1;

public class Array1D {

    public String getArrayInfo(int[] arr) {
        StringBuilder result = new StringBuilder();
        int sum = 0;

        // Tambah semua elemen array ke string
        for (int i = 0; i < arr.length; i++) {
            result.append(arr[i]);
            sum += arr[i];

            // Tambah spasi setelah setiap elemen kecuali yang terakhir
            if (i < arr.length - 1) {
                result.append(" ");
            }
        }

        // Tambah baris baru dan total jumlah
        result.append("\nSum: ").append(sum);

        return result.toString();
    }
}