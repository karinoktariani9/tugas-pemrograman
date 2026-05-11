// ============================================================
// NIM: 052057318
// Pemrograman Berbasis Perangkat Bergerak - TypeScript
// ============================================================

// ============================================================
// SOAL 1 - Pola Segitiga dari NIM
// Digit terakhir NIM = 8 → tinggi segitiga = 8
// ============================================================

function soal1_segitigaNIM(): void {
  const nim: string = "052057318";
  const tinggi: number = parseInt(nim[nim.length - 1]); // digit terakhir = 8

  console.log("=== SOAL 1: Pola Segitiga ===");
  console.log(`NIM: ${nim}`);
  console.log(`Digit terakhir: ${tinggi} → Tinggi segitiga: ${tinggi}`);
  console.log("Output:");

  for (let baris = 1; baris <= tinggi; baris++) {
    let tampilan: string = "";
    for (let angka = 1; angka <= baris; angka++) {
      tampilan += angka;
      if (angka < baris) tampilan += " ";
    }
    console.log(tampilan);
  }
}

soal1_segitigaNIM();

// ============================================================
// SOAL 2 - Deret Aritmatika dari NIM
// 2 digit terakhir NIM = 18 → awal deret = 18
// Digit ke-3 dari belakang = 3 → beda = 3
// ============================================================

function soal2_deretAritmatika(): void {
  const nim: string = "052057318";
  const dua_digit_terakhir: string = nim.slice(-2);       // "18"
  const start: number = parseInt(dua_digit_terakhir);     // 18
  const beda: number = parseInt(nim[nim.length - 3]);     // digit ke-3 dari belakang = 3

  console.log("\n=== SOAL 2: Deret Aritmatika ===");
  console.log(`NIM: ${nim}`);
  console.log(`2 digit terakhir: ${dua_digit_terakhir} → start = ${start}`);
  console.log(`Digit ke-3 dari belakang: ${beda} → beda = ${beda}`);
  console.log("Output (10 angka pertama):");

  const deret: number[] = [];
  for (let i = 0; i < 10; i++) {
    deret.push(start + i * beda);
  }
  console.log(deret.join(", "));
}

soal2_deretAritmatika();

// ============================================================
// SOAL 3 - Bilangan Prima dari NIM
// 2 digit terakhir NIM = 18, ditambah 10 → batas akhir = 28
// ============================================================

function adalahPrima(n: number): boolean {
  if (n < 2) return false;
  if (n === 2) return true;
  if (n % 2 === 0) return false;
  for (let i = 3; i <= Math.sqrt(n); i += 2) {
    if (n % i === 0) return false;
  }
  return true;
}

function soal3_bilanganPrima(): void {
  const nim: string = "052057318";
  const dua_digit_terakhir: number = parseInt(nim.slice(-2)); // 18
  const batas: number = dua_digit_terakhir + 10;              // 28

  console.log("\n=== SOAL 3: Bilangan Prima ===");
  console.log(`NIM: ${nim}`);
  console.log(`2 digit terakhir: ${dua_digit_terakhir} + 10 = ${batas} (batas akhir)`);
  console.log(`Output (bilangan prima dari 1 sampai ${batas}):`);

  const prima: number[] = [];
  for (let i = 2; i <= batas; i++) {
    if (adalahPrima(i)) {
      prima.push(i);
    }
  }
  console.log(prima.join(", "));
}

soal3_bilanganPrima();
