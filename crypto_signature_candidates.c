/* Crypto/hash signature candidates (not confirmed encryption)
 * Redacted research extract from libil2cpp.so.c.
 * String literals are replaced with <redacted-string>.
 * These are decompiler outputs, not verified standalone C programs.
 */

/*
 * Source: libil2cpp.so.c
 * Function: FUN_09c0c2fc
 * Original C line: 11742476
 * Categories: crypto_signature
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
uint FUN_09c0c2fc(long param_1,long param_2)

{
  uint uVar1;
  int iVar2;
  ulong uVar3;
  long lVar4;
  long *plVar5;
  
  lVar4 = *(long *)(param_2 + 0x20);
  if ((*(byte *)(lVar4 + 0x135) & 1) == 0) {
    lVar4 = FUN_0a57c3f4(lVar4);
  }
  uVar3 = *(ulong *)(*(long *)(lVar4 + 0xc0) + 0x68);
  if ((uVar3 & 1) != 0) {
    uVar3 = FUN_0a5d646c(*(long *)(lVar4 + 0xc0),0xd);
  }
  uVar1 = FUN_0a04b170(param_1,uVar3);
  plVar5 = *(long **)(param_1 + 8);
  if (plVar5 == (long *)0x0) {
                    // WARNING: Subroutine does not return
    FUN_0a54f20c();
  }
  FUN_0a57c468(*plVar5);
  iVar2 = (**(code **)(*plVar5 + 0x158))(plVar5,*(undefined8 *)(*plVar5 + 0x160));
  return iVar2 + 0x9e3779b9U ^ uVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_09c0c5cc
 * Original C line: 11742622
 * Categories: crypto_signature
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
uint FUN_09c0c5cc(long param_1,long param_2)

{
  uint uVar1;
  int iVar2;
  ulong uVar3;
  long lVar4;
  
  lVar4 = *(long *)(param_2 + 0x20);
  if ((*(byte *)(lVar4 + 0x135) & 1) == 0) {
    lVar4 = FUN_0a57c3f4(lVar4);
  }
  uVar3 = *(ulong *)(*(long *)(lVar4 + 0xc0) + 0x68);
  if ((uVar3 & 1) != 0) {
    uVar3 = FUN_0a5d646c(*(long *)(lVar4 + 0xc0),0xd);
  }
  uVar1 = FUN_0a04b170(param_1,uVar3);
  lVar4 = *(long *)(param_2 + 0x20);
  if ((*(byte *)(lVar4 + 0x135) & 1) == 0) {
    lVar4 = FUN_0a57c3f4(lVar4);
  }
  uVar3 = *(ulong *)(*(long *)(lVar4 + 0xc0) + 0x70);
  if ((uVar3 & 1) != 0) {
    uVar3 = FUN_0a5d646c(*(long *)(lVar4 + 0xc0),0xe);
  }
  iVar2 = FUN_0a04b170(param_1 + 4,uVar3);
  return iVar2 + 0x9e3779b9U ^ uVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_09ee70cc
 * Original C line: 11900384
 * Categories: crypto_signature
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_09ee70cc(long param_1)

{
  uint uVar1;
  long lVar2;
  
  lVar2 = *(long *)(param_1 + 0x38);
  *(undefined8 *)(param_1 + 0x30) = 0;
  if (lVar2 == 0) {
                    // WARNING: Subroutine does not return
    FUN_0a54f20c();
  }
  uVar1 = *(uint *)(lVar2 + 0x18);
  if ((((uVar1 == 0) || (*(undefined4 *)(lVar2 + 0x20) = 0x67452301, uVar1 == 1)) ||
      (*(undefined4 *)(lVar2 + 0x24) = 0xefcdab89, uVar1 < 3)) ||
     ((*(undefined4 *)(lVar2 + 0x28) = 0x98badcfe, uVar1 == 3 ||
      (*(undefined4 *)(lVar2 + 0x2c) = 0x10325476, uVar1 < 5)))) {
                    // WARNING: Subroutine does not return
    FUN_0a54f214();
  }
  *(undefined4 *)(lVar2 + 0x30) = 0xc3d2e1f0;
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_09ee9c84
 * Original C line: 11901573
 * Categories: crypto_signature
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_09ee9c84(long param_1)

{
  uint uVar1;
  long lVar2;
  
  lVar2 = *(long *)(param_1 + 0x38);
  *(undefined8 *)(param_1 + 0x30) = 0;
  if (lVar2 == 0) {
                    // WARNING: Subroutine does not return
    FUN_0a54f20c();
  }
  uVar1 = *(uint *)(lVar2 + 0x18);
  if ((((uVar1 == 0) || (*(undefined4 *)(lVar2 + 0x20) = 0x67452301, uVar1 == 1)) ||
      (*(undefined4 *)(lVar2 + 0x24) = 0xefcdab89, uVar1 < 3)) ||
     ((*(undefined4 *)(lVar2 + 0x28) = 0x98badcfe, uVar1 == 3 ||
      (*(undefined4 *)(lVar2 + 0x2c) = 0x10325476, uVar1 < 5)))) {
                    // WARNING: Subroutine does not return
    FUN_0a54f214();
  }
  *(undefined4 *)(lVar2 + 0x30) = 0xc3d2e1f0;
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_09ef4670
 * Original C line: 11907950
 * Categories: crypto_signature
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_09ef4670(long param_1)

{
  uint uVar1;
  long lVar2;
  
  lVar2 = *(long *)(param_1 + 0x28);
  *(undefined8 *)(param_1 + 0x38) = 0;
  *(undefined4 *)(param_1 + 0x48) = 0;
  if (lVar2 == 0) {
                    // WARNING: Subroutine does not return
    FUN_0a54f20c();
  }
  uVar1 = *(uint *)(lVar2 + 0x18);
  if ((((uVar1 == 0) || (*(undefined4 *)(lVar2 + 0x20) = 0x67452301, uVar1 == 1)) ||
      (*(undefined4 *)(lVar2 + 0x24) = 0xefcdab89, uVar1 < 3)) ||
     (*(undefined4 *)(lVar2 + 0x28) = 0x98badcfe, uVar1 == 3)) {
                    // WARNING: Subroutine does not return
    FUN_0a54f214();
  }
  *(undefined4 *)(lVar2 + 0x2c) = 0x10325476;
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_09ef5ca0
 * Original C line: 11908798
 * Categories: crypto_signature
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_09ef5ca0(long param_1)

{
  uint uVar1;
  undefined8 uVar2;
  long lVar3;
  
  if ((DAT_0b1f9435 & 1) == 0) {
    FUN_0a54ef70(&DAT_0ae63980);
    FUN_0a54ef70(&DAT_0ae64258);
    DAT_0b1f9435 = 1;
  }
  FUN_0a074c2c(param_1,0);
  uVar2 = FUN_0a54f058(DAT_0ae64258,5);
  *(undefined8 *)(param_1 + 0x10) = uVar2;
  thunk_FUN_0a56b08c();
  uVar2 = FUN_0a54f058(DAT_0ae63980,0x40);
  *(undefined8 *)(param_1 + 0x20) = uVar2;
  thunk_FUN_0a56b08c();
  uVar2 = FUN_0a54f058(DAT_0ae64258,0x50);
  *(undefined8 *)(param_1 + 0x30) = uVar2;
  thunk_FUN_0a56b08c();
  lVar3 = *(long *)(param_1 + 0x10);
  *(undefined8 *)(param_1 + 0x18) = 0;
  *(undefined4 *)(param_1 + 0x28) = 0;
  if (lVar3 == 0) {
                    // WARNING: Subroutine does not return
    FUN_0a54f20c();
  }
  uVar1 = *(uint *)(lVar3 + 0x18);
  if ((((uVar1 == 0) || (*(undefined4 *)(lVar3 + 0x20) = 0x67452301, uVar1 == 1)) ||
      (*(undefined4 *)(lVar3 + 0x24) = 0xefcdab89, uVar1 < 3)) ||
     ((*(undefined4 *)(lVar3 + 0x28) = 0x98badcfe, uVar1 == 3 ||
      (*(undefined4 *)(lVar3 + 0x2c) = 0x10325476, uVar1 < 5)))) {
                    // WARNING: Subroutine does not return
    FUN_0a54f214();
  }
  *(undefined4 *)(lVar3 + 0x30) = 0xc3d2e1f0;
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a196bb4
 * Original C line: 12244761
 * Categories: crypto_signature
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
uint FUN_0a196bb4(uint param_1,int param_2)

{
  return param_2 + param_1 * 0x40 + ((int)param_1 >> 2) + 0x9e3779b9 ^ param_1;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a196bd0
 * Original C line: 12244769
 * Categories: crypto_signature
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
uint FUN_0a196bd0(uint param_1,int param_2,int param_3)

{
  param_1 = param_2 + param_1 * 0x40 + ((int)param_1 >> 2) + 0x9e3779b9 ^ param_1;
  return param_3 + param_1 * 0x40 + ((int)param_1 >> 2) + 0x9e3779b9 ^ param_1;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a196c84
 * Original C line: 12244778
 * Categories: crypto_signature
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
uint FUN_0a196c84(uint param_1,int param_2,int param_3,int param_4,int param_5,int param_6)

{
  param_1 = param_2 + param_1 * 0x40 + ((int)param_1 >> 2) + 0x9e3779b9 ^ param_1;
  param_1 = param_3 + param_1 * 0x40 + ((int)param_1 >> 2) + 0x9e3779b9 ^ param_1;
  param_1 = param_4 + param_1 * 0x40 + ((int)param_1 >> 2) + 0x9e3779b9 ^ param_1;
  param_1 = param_5 + param_1 * 0x40 + ((int)param_1 >> 2) + 0x9e3779b9 ^ param_1;
  return param_6 + param_1 * 0x40 + ((int)param_1 >> 2) + 0x9e3779b9 ^ param_1;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a196ce0
 * Original C line: 12244790
 * Categories: crypto_signature
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
uint FUN_0a196ce0(void)

{
  uint uVar1;
  int in_w6;
  
  uVar1 = FUN_0a196c84();
  return in_w6 + uVar1 * 0x40 + ((int)uVar1 >> 2) + 0x9e3779b9 ^ uVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a196d0c
 * Original C line: 12244802
 * Categories: crypto_signature
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
uint FUN_0a196d0c(long param_1)

{
  uint uVar1;
  int *piVar2;
  ulong uVar3;
  long lVar4;
  
  uVar1 = 0;
  if (param_1 != 0) {
    uVar3 = *(ulong *)(param_1 + 0x18);
    if (uVar3 == 0) {
      uVar1 = 0;
    }
    else {
      if ((int)uVar3 == 0) {
                    // WARNING: Subroutine does not return
        FUN_0a54f214();
      }
      uVar1 = *(uint *)(param_1 + 0x20);
      if (1 < (int)uVar3) {
        lVar4 = (uVar3 & 0xffffffff) - 1;
        piVar2 = (int *)(param_1 + 0x24);
        do {
          lVar4 = lVar4 + -1;
          uVar1 = uVar1 * 0x40 + ((int)uVar1 >> 2) + *piVar2 + 0x9e3779b9 ^ uVar1;
          piVar2 = piVar2 + 1;
        } while (lVar4 != 0);
      }
    }
  }
  return uVar1;
}

