import java.util.*;

public class BFSGraphSearch {
    // Array label node (index -> nama node)
    static String[] labels = {"a1","a2","a3","a4","a5","a6","a7","a8"};

    // Nilai pada setiap node
    static int[] values = {5,3,8,2,7,1,9,4};

    // Struktur graf adjacency list
    static List<List<Integer>> adj = new ArrayList<>();

    // Inisialisasi graf
    static {
        for (int i = 0; i < 8; i++) adj.add(new ArrayList<>());

        addEdge(0,1); addEdge(0,2);
        addEdge(1,3); addEdge(1,4);
        addEdge(2,5);
        addEdge(3,6);
        addEdge(4,6); addEdge(4,7);
        addEdge(5,7);
    }

    // Tambah edge (graf tidak berarah)
    static void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    /**
     * Fungsi BFS lengkap dengan trace langkah demi langkah.
     * @param startIndex titik awal pencarian
     * @param targetValue nilai yang dicari
     * @return index node yang ditemukan atau -1
     */
    public static int bfsTrace(int startIndex, int targetValue) {
        boolean[] visited = new boolean[8];     // Menandai node yang sudah dikunjungi
        Queue<Integer> q = new LinkedList<>();  // Struktur BFS (FIFO)

        visited[startIndex] = true; // tandai awal sebagai dikunjungi
        q.add(startIndex);          // masukkan node awal ke antrean

        System.out.println("=== PROSES BFS ===");
        System.out.println("Mulai dari node: " + labels[startIndex] 
                           + " mencari nilai = " + targetValue + "\n");

        while (!q.isEmpty()) {

            // Tampilkan isi queue
            System.out.print("Isi Queue (depan -> belakang): ");
            for (Integer s : q) System.out.print(labels[s] + " ");
            System.out.println();

            int cur = q.poll(); // Ambil elemen paling depan queue
            System.out.println("Dequeue: " + labels[cur] + " (nilai=" + values[cur] + ")");

            // Cek apakah nilai ditemukan
            if (values[cur] == targetValue) {
                System.out.println("  *** DITEMUKAN pada node " + labels[cur] + " ***\n");
                return cur;
            }

            // Ambil tetangga
            List<Integer> neighbors = new ArrayList<>(adj.get(cur));

            // Urutkan ascending agar urutan traversal konsisten
            Collections.sort(neighbors);

            // Masukkan tetangga yang belum dikunjungi
            for (int nei : neighbors) {
                if (!visited[nei]) {
                    visited[nei] = true;
                    q.add(nei);
                    System.out.println("  -> Enqueue: " + labels[nei]);
                }
            }

            System.out.println();
        }

        System.out.println("Nilai tidak ditemukan dalam graf.");
        return -1;
    }

    public static void main(String[] args) {
        int start = 0;  // mulai dari a1
        int target = 7; // mencari nilai 7

        int hasil = bfsTrace(start, target);

        if (hasil >= 0)
            System.out.println("Hasil akhir: ditemukan pada node " + labels[hasil]);
        else
            System.out.println("Hasil akhir: nilai tidak ditemukan.");
    }
}
