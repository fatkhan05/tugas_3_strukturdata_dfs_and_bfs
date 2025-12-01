import java.util.*;

public class DFSGraphSearch {
    // Array label node (index -> nama node)
    static String[] labels = {"a1","a2","a3","a4","a5","a6","a7","a8"};

    // Nilai pada setiap node (index -> nilai)
    static int[] values = {5,3,8,2,7,1,9,4};

    // Struktur graf menggunakan adjacency list
    static List<List<Integer>> adj = new ArrayList<>();

    // Blok statis untuk inisialisasi graf
    static {
        // Membuat list kosong untuk setiap node
        for (int i = 0; i < 8; i++) adj.add(new ArrayList<>());

        // Menambahkan edge (graf tidak berarah)
        addEdge(0,1); addEdge(0,2);
        addEdge(1,3); addEdge(1,4);
        addEdge(2,5);
        addEdge(3,6);
        addEdge(4,6); addEdge(4,7);
        addEdge(5,7);
    }

    // Fungsi untuk menambah hubungan (edge) antar node
    static void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u); // graf tidak berarah → kedua arah ditambahkan
    }

    /**
     * Fungsi DFS versi iteratif dengan menampilkan tahap pencarian.
     * @param startIndex node awal pencarian
     * @param targetValue nilai yang ingin dicari
     * @return index node yang ditemukan atau -1 jika tidak ditemukan
     */
    public static int dfsIterativeTrace(int startIndex, int targetValue) {
        boolean[] visited = new boolean[8];     // Menandai node yang telah dikunjungi
        Stack<Integer> stack = new Stack<>();  // Struktur data DFS (LIFO)

        stack.push(startIndex);                // Dorong node awal ke stack

        System.out.println("=== PROSES DFS ===");
        System.out.println("Mulai dari node: " + labels[startIndex] 
                           + " mencari nilai = " + targetValue + "\n");

        while (!stack.isEmpty()) {

            // Menampilkan isi stack
            System.out.print("Isi Stack (bawah -> atas): ");
            for (Integer s : stack) System.out.print(labels[s] + " ");
            System.out.println();

            int cur = stack.pop(); // Ambil elemen paling atas stack
            System.out.println("Pop: " + labels[cur] + " (nilai=" + values[cur] + ")");

            // Jika sudah pernah dikunjungi, skip
            if (visited[cur]) {
                System.out.println("  -> Node ini sudah dikunjungi, lewati.\n");
                continue;
            }

            // Tandai sebagai telah dikunjungi
            visited[cur] = true;
            System.out.println("  -> Tandai dikunjungi: " + labels[cur]);

            // Cek apakah nilai sesuai
            if (values[cur] == targetValue) {
                System.out.println("  *** DITEMUKAN pada node " + labels[cur] + " ***\n");
                return cur;
            }

            // Mengambil tetangga (neighbors)
            List<Integer> neighbors = new ArrayList<>(adj.get(cur));

            // Sort descending → agar traversal konsisten urutannya
            Collections.sort(neighbors, Collections.reverseOrder());

            // Push tetangga ke stack jika belum dikunjungi
            for (int nei : neighbors) {
                if (!visited[nei]) {
                    stack.push(nei);
                    System.out.println("  -> Push ke stack: " + labels[nei]);
                }
            }

            System.out.println();
        }

        System.out.println("Nilai tidak ditemukan dalam graf.");
        return -1;
    }

    public static void main(String[] args) {
        int start = 0;  // mulai dari node a1
        int target = 7; // nilai yang dicari adalah 7

        int hasil = dfsIterativeTrace(start, target);

        if (hasil >= 0)
            System.out.println("Hasil akhir: ditemukan pada node " + labels[hasil]);
        else
            System.out.println("Hasil akhir: nilai tidak ditemukan.");
    }
}
