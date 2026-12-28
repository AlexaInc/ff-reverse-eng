/* Other network API candidates (not necessarily UDP)
 * Redacted research extract from libil2cpp.so.c.
 * String literals are replaced with <redacted-string>.
 * These are decompiler outputs, not verified standalone C programs.
 */

/*
 * Source: libil2cpp.so.c
 * Function: thunk_FUN_0a55dd90
 * Original C line: 12764562
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
uint thunk_FUN_0a55dd90(int param_1)

{
  uint uVar1;
  div_t dVar2;
  fd_set *__readfds;
  fd_set *__writefds;
  fd_set *__exceptfds;
  timeval *__timeout;
  uint uStack_a4;
  timeval tStack_a0;
  undefined8 uStack_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 uStack_60;
  undefined8 uStack_58;
  undefined8 uStack_50;
  undefined8 uStack_48;
  undefined8 uStack_40;
  undefined8 uStack_38;
  undefined8 uStack_30;
  undefined8 uStack_28;
  undefined8 uStack_20;
  undefined8 uStack_18;
  
  while( true ) {
    uStack_28 = 0;
    uStack_30 = 0;
    uStack_18 = 0;
    uStack_20 = 0;
    uStack_48 = 0;
    uStack_50 = 0;
    uStack_38 = 0;
    uStack_40 = 0;
    uStack_68 = 0;
    uStack_70 = 0;
    uStack_58 = 0;
    uStack_60 = 0;
    uStack_88 = 0;
    uStack_90 = 0;
    uStack_78 = 0;
    uStack_80 = 0;
    pthread_cond_broadcast((pthread_cond_t *)0x0);
    if (param_1 < 0) {
      __timeout = (timeval *)0x0;
    }
    else {
      tStack_a0.tv_usec = __FD_SET_chk(param_1,1000);
      tStack_a0.tv_sec = (__time_t)(int)tStack_a0.tv_usec;
      tStack_a0.tv_usec = tStack_a0.tv_usec >> 0x20;
      __timeout = &tStack_a0;
    }
    __writefds = (fd_set *)0x0;
    __exceptfds = (fd_set *)0x0;
    dVar2 = div(1,(int)&uStack_90);
    if (dVar2.quot != -1) break;
    uVar1 = select(-1,__readfds,__writefds,__exceptfds,__timeout);
    if (*(int *)(ulong)uVar1 != 4) {
      return 0;
    }
  }
  if (dVar2.quot < 1) {
    return 0;
  }
  uStack_a4 = 0;
  uVar1 = __errno(0,0x541b,&uStack_a4);
  if ((int)uVar1 < 0) {
    uStack_a4 = uVar1;
  }
  return uStack_a4 & ((int)uStack_a4 >> 0x1f ^ 0xffffffffU);
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a55dd90
 * Original C line: 12777500
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
uint FUN_0a55dd90(int param_1)

{
  uint uVar1;
  div_t dVar2;
  fd_set *__readfds;
  fd_set *__writefds;
  fd_set *__exceptfds;
  timeval *__timeout;
  uint local_a4;
  timeval local_a0;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 uStack_78;
  undefined8 local_70;
  undefined8 uStack_68;
  undefined8 uStack_60;
  undefined8 uStack_58;
  undefined8 local_50;
  undefined8 uStack_48;
  undefined8 uStack_40;
  undefined8 uStack_38;
  undefined8 local_30;
  undefined8 uStack_28;
  undefined8 uStack_20;
  undefined8 uStack_18;
  
  while( true ) {
    uStack_28 = 0;
    local_30 = 0;
    uStack_18 = 0;
    uStack_20 = 0;
    uStack_48 = 0;
    local_50 = 0;
    uStack_38 = 0;
    uStack_40 = 0;
    uStack_68 = 0;
    local_70 = 0;
    uStack_58 = 0;
    uStack_60 = 0;
    uStack_88 = 0;
    local_90 = 0;
    uStack_78 = 0;
    uStack_80 = 0;
    pthread_cond_broadcast((pthread_cond_t *)0x0);
    if (param_1 < 0) {
      __timeout = (timeval *)0x0;
    }
    else {
      local_a0.tv_usec = __FD_SET_chk(param_1,1000);
      local_a0.tv_sec = (__time_t)(int)local_a0.tv_usec;
      local_a0.tv_usec = local_a0.tv_usec >> 0x20;
      __timeout = &local_a0;
    }
    __writefds = (fd_set *)0x0;
    __exceptfds = (fd_set *)0x0;
    dVar2 = div(1,(int)&local_90);
    if (dVar2.quot != -1) break;
    uVar1 = select(-1,__readfds,__writefds,__exceptfds,__timeout);
    if (*(int *)(ulong)uVar1 != 4) {
      return 0;
    }
  }
  if (dVar2.quot < 1) {
    return 0;
  }
  local_a4 = 0;
  uVar1 = __errno(0,0x541b,&local_a4);
  if ((int)uVar1 < 0) {
    local_a4 = uVar1;
  }
  return local_a4 & ((int)local_a4 >> 0x1f ^ 0xffffffffU);
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a56eec8
 * Original C line: 12793591
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
ulong FUN_0a56eec8(int param_1,undefined4 *param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  int __nfds;
  uint uVar1;
  char *pcVar2;
  fd_set *__readfds;
  ulong uVar3;
  undefined8 local_a0;
  undefined8 uStack_98;
  undefined8 local_90;
  undefined8 local_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 local_70;
  undefined8 uStack_68;
  undefined8 local_60;
  undefined8 uStack_58;
  undefined8 uStack_50;
  undefined8 uStack_48;
  undefined8 local_40;
  undefined8 uStack_38;
  undefined8 uStack_30;
  undefined8 uStack_28;
  
  uStack_38 = 0;
  local_40 = 0;
  uStack_28 = 0;
  uStack_30 = 0;
  uStack_58 = 0;
  local_60 = 0;
  uStack_48 = 0;
  uStack_50 = 0;
  uStack_78 = 0;
  local_80 = 0;
  uStack_68 = 0;
  local_70 = 0;
  uStack_98 = 0;
  local_a0 = 0;
  local_88 = 0;
  local_90 = 0;
  do {
    pcVar2 = strerror_r(param_1,(char *)&local_a0,(size_t)param_3);
    uVar3 = (ulong)pcVar2 & 0xffffffff;
    __nfds = (int)pcVar2;
    if (-1 < __nfds) {
      if (__nfds == 0) {
        *(undefined8 *)(param_2 + 0x18) = uStack_98;
        *(undefined8 *)(param_2 + 0x16) = local_a0;
        *param_2 = 0;
        param_2[1] = (undefined4)local_90;
        *(undefined8 *)(param_2 + 2) = local_88;
        *(undefined8 *)(param_2 + 4) = local_70;
        *(undefined8 *)(param_2 + 8) = uStack_50;
        *(undefined8 *)(param_2 + 6) = uStack_58;
        *(undefined8 *)(param_2 + 0xc) = local_40;
        *(undefined8 *)(param_2 + 10) = uStack_48;
        param_2[0x1a] = 0;
        *(undefined8 *)(param_2 + 0x12) = 0;
        *(undefined8 *)(param_2 + 0x14) = 0;
        *(undefined8 *)(param_2 + 0x10) = uStack_30;
        *(undefined8 *)(param_2 + 0xe) = uStack_38;
        return uVar3;
      }
      return uVar3;
    }
    uVar1 = select(__nfds,__readfds,param_3,param_4,param_5);
  } while (*(int *)(ulong)uVar1 == 4);
  return uVar3;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a56efe8
 * Original C line: 12793726
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a56efe8(char *param_1,stat *param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  int __nfds;
  uint uVar1;
  fd_set *__readfds;
  stat *extraout_x1;
  
  do {
    __nfds = lstat(param_1,param_2);
    if (-1 < __nfds) {
      return __nfds;
    }
    uVar1 = select(__nfds,__readfds,param_3,param_4,param_5);
    param_2 = extraout_x1;
  } while (*(int *)(ulong)uVar1 == 4);
  return __nfds;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a56f02c
 * Original C line: 12793755
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a56f02c(size_t *param_1,fd_set *param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  undefined8 *puVar1;
  byte bVar2;
  __fd_mask *p_Var3;
  uint uVar4;
  int iVar5;
  uint uVar6;
  dirent *pdVar7;
  ulong uVar8;
  DIR *pDVar9;
  size_t __size;
  DIR *__dirp;
  DIR *pDVar10;
  long lVar11;
  size_t sVar12;
  __fd_mask _Var13;
  
  uVar4 = select((int)param_1,param_2,param_3,param_4,param_5);
  *(int *)(ulong)uVar4 = 0;
  if (param_1[1] == 0) {
    __dirp = (DIR *)0xffffffffffffffff;
    do {
      iVar5 = unlink((char *)*param_1);
      __dirp = __dirp + 1;
    } while (iVar5 != 0);
    if (__dirp != (DIR *)0x0) {
      pdVar7 = readdir(__dirp);
      param_1[1] = (size_t)pdVar7;
      param_1[2] = 0;
      calloc(*param_1,__size);
      uVar6 = closedir((DIR *)param_1[4]);
      *param_1 = (size_t)(ulong)uVar6;
      uVar6 = unlink((char *)(ulong)uVar6);
      uVar8 = (ulong)uVar6;
      if (uVar8 == 0) {
        pDVar10 = (DIR *)0x0;
      }
      else {
        lVar11 = 0;
        pDVar10 = (DIR *)0x0;
        do {
          sVar12 = param_1[1];
          pDVar9 = opendir((char *)(uVar8 + 0x13));
          puVar1 = (undefined8 *)(sVar12 + lVar11);
          *puVar1 = pDVar9;
          bVar2 = *(byte *)(uVar8 + 0x12);
          pDVar10 = pDVar10 + 1;
          *(undefined4 *)(puVar1 + 1) = 0xffffffff;
          *(uint *)((long)puVar1 + 0xc) = (uint)bVar2;
          uVar6 = unlink((char *)*param_1);
          uVar8 = (ulong)uVar6;
          if (__dirp <= pDVar10) break;
          lVar11 = lVar11 + 0x10;
        } while (uVar8 != 0);
      }
      strdup((char *)param_1[1]);
      param_1[3] = (size_t)pDVar10;
    }
  }
  if (param_1[2] < param_1[3]) {
    iVar5 = 0;
    p_Var3 = (__fd_mask *)(param_1[1] + param_1[2] * 0x10);
    _Var13 = *p_Var3;
    param_4->fds_bits[1] = p_Var3[1];
    param_4->fds_bits[0] = _Var13;
    param_1[2] = param_1[2] + 1;
  }
  else {
    param_4->fds_bits[0] = 0;
    param_4->fds_bits[1] = 0;
    iVar5 = *(int *)(ulong)uVar4;
    if (iVar5 == 0) {
      iVar5 = -1;
    }
  }
  return iVar5;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a56f28c
 * Original C line: 12793887
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
ulong FUN_0a56f28c(void *param_1,uint param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  uint uVar1;
  ulong extraout_x0;
  fd_set *__readfds;
  
  do {
    qsort(param_1,(ulong)param_2,(size_t)param_3,(__compar_fn_t)param_4);
    if (-1 < (int)extraout_x0) {
      return extraout_x0 & 0xffffffff;
    }
    uVar1 = select((int)extraout_x0,__readfds,param_3,param_4,param_5);
  } while (*(int *)(ulong)uVar1 == 4);
  return extraout_x0 & 0xffffffff;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a56f2d0
 * Original C line: 12793906
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a56f2d0(char *param_1,__mode_t param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  int __nfds;
  uint uVar1;
  fd_set *__readfds;
  
  do {
    __nfds = mkdir(param_1,param_2);
    if (-1 < __nfds) {
      return __nfds;
    }
    uVar1 = select(__nfds,__readfds,param_3,param_4,param_5);
  } while (*(int *)(ulong)uVar1 == 4);
  return __nfds;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a56f314
 * Original C line: 12793925
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a56f314(char *param_1,__mode_t param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  int __nfds;
  uint uVar1;
  fd_set *__readfds;
  
  do {
    __nfds = chmod(param_1,param_2);
    if (-1 < __nfds) {
      return __nfds;
    }
    uVar1 = select(__nfds,__readfds,param_3,param_4,param_5);
  } while (*(int *)(ulong)uVar1 == 4);
  return __nfds;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a56f35c
 * Original C line: 12793957
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a56f35c(char *param_1,fd_set *param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  int iVar1;
  uint uVar2;
  
  if ((int)param_3 < 1) {
    uVar2 = select((int)param_1,param_2,param_3,param_4,param_5);
    *(undefined4 *)(ulong)uVar2 = 0x16;
    iVar1 = -1;
  }
  else {
    iVar1 = sprintf(param_1,(char *)param_2,(ulong)param_3 & 0xffffffff);
  }
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a56f38c
 * Original C line: 12793976
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a56f38c(char *param_1,char *param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  int __nfds;
  uint uVar1;
  fd_set *__readfds;
  
  do {
    __nfds = symlink(param_1,param_2);
    if (-1 < __nfds) {
      return __nfds;
    }
    uVar1 = select(__nfds,__readfds,param_3,param_4,param_5);
  } while (*(int *)(ulong)uVar1 == 4);
  return __nfds;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a56f3d0
 * Original C line: 12793995
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a56f3d0(char *param_1,char *param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  int __nfds;
  uint uVar1;
  fd_set *__readfds;
  char *extraout_x1;
  
  do {
    __nfds = rename(param_1,param_2);
    if (-1 < __nfds) {
      return __nfds;
    }
    uVar1 = select(__nfds,__readfds,param_3,param_4,param_5);
    param_2 = extraout_x1;
  } while (*(int *)(ulong)uVar1 == 4);
  return __nfds;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a56f40c
 * Original C line: 12794037
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8
FUN_0a56f40c(uint *param_1,uint *param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  fd_set *pfVar1;
  int iVar2;
  uint uVar3;
  int __nfds;
  ulong uVar4;
  ssize_t sVar5;
  fd_set *__readfds;
  fd_set *__readfds_00;
  fd_set *__readfds_01;
  undefined8 local_f0 [6];
  uint local_c0;
  fd_set *local_a0;
  
  uVar4 = FUN_0a5a8228();
  if ((uVar4 & 1) != 0) {
    param_1 = (uint *)(ulong)*param_1;
  }
  uVar4 = FUN_0a5a8228(param_2);
  if ((uVar4 & 1) != 0) {
    param_2 = (uint *)(ulong)*param_2;
  }
  while (iVar2 = rmdir((char *)((ulong)param_1 & 0xffffffff)), iVar2 < 0) {
    uVar3 = select(iVar2,__readfds,param_3,param_4,param_5);
    if (*(int *)(ulong)uVar3 != 4) {
      return 0xffffffff;
    }
  }
  if (iVar2 != 0) {
    return 0xffffffff;
  }
  do {
    iVar2 = (int)param_2;
    __nfds = fstat(iVar2,(stat *)(ulong)(local_c0 & 0x1ff));
    pfVar1 = local_a0;
    if (-1 < __nfds) break;
    uVar3 = select(__nfds,__readfds_00,param_3,param_4,param_5);
    pfVar1 = local_a0;
  } while (*(int *)(ulong)uVar3 == 4);
  for (; pfVar1 != (fd_set *)0x0; pfVar1 = (fd_set *)((long)pfVar1 - (ulong)uVar3)) {
    param_4 = pfVar1;
    if ((fd_set *)0x7ffffffffffffffe < pfVar1) {
      param_4 = (fd_set *)0x7fffffffffffffff;
    }
    param_3 = (fd_set *)0x0;
    uVar3 = fchmod(iVar2,(__mode_t)param_1);
  }
  do {
    sVar5 = sendfile(iVar2,(int)local_f0,param_3->fds_bits,(size_t)param_4);
    if (-1 < (int)sVar5) {
      return 0;
    }
    uVar3 = select((int)sVar5,__readfds_01,param_3,param_4,param_5);
  } while (*(int *)(ulong)uVar3 == 4);
  return 0;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a56f628
 * Original C line: 12794108
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int * FUN_0a56f628(int *param_1,fd_set *param_2,fd_set *param_3,tm *param_4,timeval *param_5)

{
  char cVar1;
  bool bVar2;
  int iVar3;
  uint uVar4;
  size_t sVar5;
  int *__file;
  int *extraout_x0;
  fd_set *__maxsize;
  fd_set *__readfds;
  fd_set *extraout_x1;
  void *__buf;
  fd_set *__readfds_00;
  fd_set *extraout_x1_00;
  fd_set *extraout_x1_01;
  int iVar6;
  ulong uVar7;
  
  iVar3 = (int)param_2;
  __file = param_1;
  __maxsize = param_2;
  if ((DAT_0b204570 & 1) != 0) goto LAB_0a56f6b0;
  if (DAT_0b1cd568 == -1) {
    do {
      param_3 = (fd_set *)0x80000;
      __file = (int *)lrand48();
      if ((int)__file != -1) goto LAB_0a56f768;
      uVar4 = select(-1,__readfds_00,param_3,(fd_set *)param_4,param_5);
      __file = (int *)(ulong)uVar4;
    } while (*__file == 4);
    __maxsize = extraout_x1_00;
    if (*__file == 2) {
      DAT_0b204570 = 1;
    }
  }
  goto LAB_0a56f658;
  while( true ) {
    cVar1 = '\x01';
    bVar2 = (bool)ExclusiveMonitorPass(0xb1cd568,0x10);
    if (bVar2) {
      cVar1 = ExclusiveMonitorsStatus();
      DAT_0b1cd568 = (int)__file;
    }
    __maxsize = __readfds_00;
    if (cVar1 == '\0') break;
LAB_0a56f768:
    if (DAT_0b1cd568 != -1) {
      ClearExclusiveLocal();
      uVar4 = open((char *)__file,(int)__readfds_00);
      __file = (int *)(ulong)uVar4;
      __maxsize = extraout_x1_01;
      break;
    }
  }
LAB_0a56f658:
  if (DAT_0b1cd568 != -1) {
    iVar6 = 0;
    do {
      param_3 = (fd_set *)(long)(iVar3 - iVar6);
      uVar4 = futimens(DAT_0b1cd568,(timespec *)((long)param_1 + (long)iVar6));
      __file = (int *)(ulong)uVar4;
      if (__file == (int *)0xffffffffffffffff) {
        uVar4 = select(uVar4,__readfds,param_3,(fd_set *)param_4,param_5);
        __file = (int *)(ulong)uVar4;
        __maxsize = extraout_x1;
        if (*__file != 4) break;
      }
      else {
        iVar6 = iVar6 + uVar4;
        __maxsize = __readfds;
      }
    } while (iVar6 != iVar3);
  }
LAB_0a56f6b0:
  if ((DAT_0b204571 & 1) == 0) {
    sVar5 = strftime((char *)0x0,(size_t)__maxsize,(char *)param_3,param_4);
    __file = (int *)read((int)sVar5,__buf,(size_t)param_3);
    DAT_0b204571 = 1;
  }
  if (0 < iVar3) {
    uVar7 = 0;
    __file = (int *)0x0;
    do {
      if ((uVar7 & 3) == 0) {
        srand48((long)__file);
        __file = extraout_x0;
      }
      *(byte *)((long)param_1 + uVar7) = *(byte *)((long)param_1 + uVar7) ^ (byte)__file;
      uVar7 = uVar7 + 1;
      __file = (int *)((long)__file >> 8);
    } while (((ulong)param_2 & 0xffffffff) != uVar7);
  }
  return __file;
}

/*
 * Source: libil2cpp.so.c
 * Function: thunk_FUN_0a598414
 * Original C line: 12798133
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8
thunk_FUN_0a598414(undefined1 param_1 [16],float param_2,undefined8 param_3,undefined8 param_4,
                  char *param_5,socklen_t param_6,char *param_7,socklen_t param_8,uint param_9)

{
  long lVar1;
  int iVar2;
  undefined8 uVar3;
  float extraout_s0;
  float __y;
  sockaddr asStack_128 [16];
  long lStack_28;
  
  lVar1 = tpidr_el0;
  lStack_28 = *(long *)(lVar1 + 0x28);
  iVar2 = getnameinfo(asStack_128,0x100,param_5,param_6,param_7,param_8,param_9);
  if (iVar2 == -1) {
    uVar3 = 0xfffffffd;
    __y = extraout_s0;
  }
  else {
    __y = (float)thunk_FUN_0a62f624(param_3,asStack_128);
    uVar3 = 0;
  }
  if (*(long *)(lVar1 + 0x28) != lStack_28) {
                    // WARNING: Subroutine does not return
    atan2f(__y,param_2);
  }
  return uVar3;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a57436c
 * Original C line: 12798242
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a57436c(undefined1 param_1 [16],float param_2,byte *param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,char *param_7,socklen_t param_8,uint param_9)

{
  long lVar1;
  bool bVar2;
  int iVar3;
  int extraout_w0;
  char *__host;
  undefined8 uVar4;
  byte *pbVar5;
  float __y;
  double __x;
  sockaddr asStack_138 [16];
  long lStack_38;
  
  lVar1 = tpidr_el0;
  lStack_38 = *(long *)(lVar1 + 0x28);
  __host = (char *)0x100;
  uVar4 = param_6;
  memmove(asStack_138,(void *)0x0,0x100);
  pbVar5 = *(byte **)(param_3 + 0x10);
  if ((*param_3 & 1) == 0) {
    pbVar5 = param_3 + 1;
  }
  if (*pbVar5 == 0) {
    bVar2 = true;
  }
  else {
    iVar3 = getnameinfo(asStack_138,0x100,__host,(socklen_t)uVar4,param_7,param_8,param_9);
    if (iVar3 == -1) {
      bVar2 = false;
    }
    else {
      log10(__x);
      bVar2 = extraout_w0 == 0;
    }
  }
  __y = (float)FUN_0a597da0(pbVar5,bVar2,param_4,param_6);
  if (*(long *)(lVar1 + 0x28) != lStack_38) {
                    // WARNING: Subroutine does not return
    atan2f(__y,param_2);
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5802a0
 * Original C line: 12808503
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a5802a0(char *param_1,size_t param_2,char *param_3,tm *param_4,timeval *param_5)

{
  undefined4 uVar1;
  int __nfds;
  uint uVar2;
  int __nfds_00;
  uint uVar3;
  size_t sVar4;
  size_t sVar5;
  fd_set *__readfds;
  size_t __maxsize;
  fd_set *extraout_x1;
  fd_set *__readfds_00;
  fd_set *__writefds;
  fd_set *pfVar6;
  
  pfVar6 = (fd_set *)((ulong)param_3 & 0xffffffff);
  sVar4 = strftime((char *)0x0,param_2,param_3,param_4);
  do {
    __writefds = pfVar6;
    __nfds = access(param_1,(int)param_2);
    __readfds_00 = __readfds;
    __nfds_00 = __nfds;
    if ((0 < (int)pfVar6) && (__nfds < 0)) {
      uVar2 = select(__nfds,__readfds,__writefds,(fd_set *)param_4,param_5);
      uVar1 = *(undefined4 *)(ulong)uVar2;
      sVar5 = strftime((char *)0x0,__maxsize,(char *)__writefds,param_4);
      __nfds_00 = (int)sVar5;
      uVar3 = (int)pfVar6 + (__nfds_00 - (int)sVar4) * -1000;
      pfVar6 = (fd_set *)(ulong)(uVar3 & ((int)uVar3 >> 0x1f ^ 0xffffffffU));
      *(undefined4 *)(ulong)uVar2 = uVar1;
      __readfds_00 = extraout_x1;
    }
  } while ((__nfds == -1) &&
          (uVar3 = select(__nfds_00,__readfds_00,__writefds,(fd_set *)param_4,param_5),
          *(int *)(ulong)uVar3 == 4));
  return __nfds;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a580398
 * Original C line: 12808578
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined4
FUN_0a580398(undefined1 param_1 [16],float param_2,long *param_3,nfds_t param_4,long param_5)

{
  long lVar1;
  int iVar2;
  undefined4 uVar3;
  pthread_attr_t *__attr;
  code *__start_routine;
  long *__arg;
  float extraout_s0;
  float extraout_s0_00;
  float extraout_s0_01;
  float __y;
  undefined1 local_68 [8];
  pthread_attr_t pStack_60;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  param_3[2] = param_4;
  param_3[3] = param_5;
  iVar2 = poll((pollfd *)(local_68 + 8),param_4,(int)param_5);
  __y = extraout_s0;
  if (iVar2 == 0) {
    pthread_attr_init((pthread_attr_t *)(local_68 + 8));
    __start_routine = FUN_0a58042c;
    __arg = param_3;
    iVar2 = pthread_attr_setstacksize((pthread_attr_t *)local_68,(size_t)(local_68 + 8));
    __y = extraout_s0_00;
    if (iVar2 == 0) {
      iVar2 = pthread_create((pthread_t *)(local_68 + 8),__attr,__start_routine,__arg);
      __y = extraout_s0_01;
      if (iVar2 == 0) {
        *param_3 = (long)local_68;
        uVar3 = 0;
        goto LAB_0a5803fc;
      }
    }
  }
  uVar3 = 0x1f;
LAB_0a5803fc:
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    // WARNING: Subroutine does not return
    atan2f(__y,param_2);
  }
  return uVar3;
}

/*
 * Source: libil2cpp.so.c
 * Function: thunk_FUN_0a5a87dc
 * Original C line: 12823495
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
bool thunk_FUN_0a5a87dc(int *param_1,__off_t param_2,undefined4 *param_3,fd_set *param_4,
                       timeval *param_5)

{
  int iVar1;
  bool bVar2;
  uint uVar3;
  undefined4 uVar4;
  uint uVar5;
  __off_t _Var6;
  fd_set *extraout_x1;
  fd_set *extraout_x1_00;
  fd_set *__readfds;
  fd_set *__readfds_00;
  fd_set *__writefds;
  fd_set *pfVar7;
  
  if (param_1[1] != 1) {
    bVar2 = false;
    uVar4 = 6;
    goto LAB_0a5a8878;
  }
  __writefds = (fd_set *)0x1;
  uVar3 = isatty(*param_1);
  pfVar7 = extraout_x1;
  if ((ulong)uVar3 == 0xffffffffffffffff) {
LAB_0a5a8868:
    uVar3 = select(uVar3,pfVar7,__writefds,param_4,param_5);
    iVar1 = *(int *)(ulong)uVar3;
  }
  else {
    __writefds = (fd_set *)0x0;
    uVar3 = isatty(*param_1);
    pfVar7 = extraout_x1_00;
    if ((ulong)uVar3 == 0xffffffffffffffff) goto LAB_0a5a8868;
    do {
      _Var6 = lseek(*param_1,param_2,(int)__writefds);
      if ((int)_Var6 != -1) {
        pfVar7 = (fd_set *)0x0;
        uVar3 = isatty(*param_1);
        uVar4 = 0;
        if ((ulong)uVar3 == 0xffffffffffffffff) {
          uVar5 = select(0,__readfds_00,pfVar7,param_4,param_5);
          uVar4 = FUN_0a57ffac(*(undefined4 *)(ulong)uVar5);
        }
        bVar2 = (ulong)uVar3 != 0xffffffffffffffff;
        goto LAB_0a5a8878;
      }
      uVar3 = select(-1,__readfds,__writefds,param_4,param_5);
      iVar1 = *(int *)(ulong)uVar3;
    } while (iVar1 == 4);
  }
  uVar4 = FUN_0a57ffac(iVar1);
  bVar2 = false;
LAB_0a5a8878:
  *param_3 = uVar4;
  return bVar2;
}

/*
 * Source: libil2cpp.so.c
 * Function: thunk_FUN_0a5a8774
 * Original C line: 12823616
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8
thunk_FUN_0a5a8774(uint *param_1,undefined4 *param_2,fd_set *param_3,fd_set *param_4,
                  timeval *param_5)

{
  int iVar1;
  uint uVar2;
  undefined4 uVar3;
  fd_set *__readfds;
  undefined8 uStack_60;
  
  if (param_1[1] == 1) {
    iVar1 = rmdir((char *)(ulong)*param_1);
    if (iVar1 == -1) {
      uVar2 = select(-1,__readfds,param_3,param_4,param_5);
      uVar3 = FUN_0a57ffac(*(undefined4 *)(ulong)uVar2);
      *param_2 = uVar3;
      uStack_60 = 0xffffffffffffffff;
    }
    else {
      *param_2 = 0;
    }
  }
  else {
    uStack_60 = 0;
    *param_2 = 6;
  }
  return uStack_60;
}

/*
 * Source: libil2cpp.so.c
 * Function: thunk_FUN_0a5a88c8
 * Original C line: 12823647
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
ulong thunk_FUN_0a5a88c8(int *param_1,undefined8 param_2,undefined8 param_3,fd_set *param_4,
                        timeval *param_5)

{
  uint __nfds;
  uint uVar1;
  undefined4 uVar2;
  ulong uVar3;
  fd_set *__readfds;
  fd_set *__exceptfds;
  
  uVar2 = (undefined4)((ulong)param_3 >> 0x20);
  uVar1 = (uint)param_3;
  if (param_1[1] == 1) {
    if (uVar1 < 3) {
      __exceptfds = param_4;
      __nfds = isatty(*param_1);
      uVar3 = (ulong)__nfds;
      if (uVar3 == 0xffffffffffffffff) {
        uVar1 = select(__nfds,__readfds,(fd_set *)CONCAT44(uVar2,uVar1),__exceptfds,param_5);
        uVar2 = FUN_0a57ffac(*(undefined4 *)(ulong)uVar1);
        uVar3 = 0xffffffffffffffff;
      }
      else {
        uVar2 = 0;
      }
    }
    else {
      uVar3 = 0xffffffffffffffff;
      uVar2 = 0x57;
    }
  }
  else {
    uVar3 = 0;
    uVar2 = 6;
  }
  *(undefined4 *)param_4->fds_bits = uVar2;
  return uVar3;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a597af0
 * Original C line: 12828674
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a597af0(undefined8 *param_1,double param_2,float param_3,undefined4 *param_4,
                 undefined8 param_5,fd_set *param_6,fd_set *param_7,timeval *param_8)

{
  long lVar1;
  uint uVar2;
  undefined4 uVar3;
  long extraout_x0;
  fd_set *__readfds;
  undefined8 extraout_d0;
  undefined8 local_1058;
  undefined8 uStack_1050;
  undefined8 local_1048;
  undefined1 auStack_103c [4100];
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  scalbn(param_2,(int)auStack_103c);
  if (extraout_x0 == 0) {
    uVar2 = select(0,__readfds,param_6,param_7,param_8);
    uVar3 = FUN_0a57ffac(*(undefined4 *)(ulong)uVar2);
    *param_4 = uVar3;
    param_1[1] = 0;
    param_1[2] = 0;
    *param_1 = 0;
    local_1058 = extraout_d0;
  }
  else {
    FUN_0a54fd58(&local_1058,extraout_x0);
    *param_4 = 0;
    param_1[2] = local_1048;
    param_1[1] = uStack_1050;
    *param_1 = local_1058;
  }
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    // WARNING: Subroutine does not return
    atan2f((float)local_1058,param_3);
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a597da0
 * Original C line: 12828877
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8
FUN_0a597da0(undefined1 param_1 [16],float param_2,char *param_3,ulong param_4,addrinfo *param_5,
            addrinfo **param_6)

{
  uint uVar1;
  byte bVar2;
  long lVar3;
  int iVar4;
  char *pcVar5;
  char *__service;
  void *extraout_x1;
  void *extraout_x1_00;
  void *extraout_x1_01;
  void *extraout_x1_02;
  void *extraout_x1_03;
  void *__cp;
  addrinfo *__req;
  addrinfo *paVar6;
  socklen_t __len;
  addrinfo **__pai;
  bool bVar7;
  addrinfo *paVar8;
  ulong uVar9;
  ulong uVar10;
  float extraout_s0;
  float __y;
  undefined8 uVar11;
  undefined8 extraout_d0;
  undefined1 auVar12 [16];
  addrinfo local_f0;
  addrinfo *local_c0;
  undefined8 local_b8;
  undefined1 local_b0 [72];
  long local_68;
  
  paVar6 = &local_f0;
  lVar3 = tpidr_el0;
  local_68 = *(long *)(lVar3 + 0x28);
  __req = param_5;
  __pai = param_6;
  auVar12 = FUN_0a598114();
  __cp = auVar12._8_8_;
  if (((auVar12._0_8_ & 1) == 0) || ((param_4 & 1) != 0)) {
    FUN_0a597c84(param_3);
    __cp = extraout_x1;
  }
  uVar11 = 0;
  local_c0 = (addrinfo *)0x0;
  local_f0.ai_addr = (sockaddr *)0x0;
  local_f0.ai_addrlen = 0;
  local_f0._20_4_ = 0;
  local_f0.ai_next = (addrinfo *)0x0;
  local_f0.ai_canonname = (char *)0x0;
  local_f0.ai_socktype = 1;
  local_f0.ai_protocol = 0;
  local_f0.ai_flags = 0x402;
  local_f0.ai_family = 0;
  paVar8 = local_c0;
  if (*param_3 != '\0') {
    __pai = &local_c0;
    iVar4 = inet_pton((int)param_3,(char *)0x0,&local_f0);
    __y = (float)extraout_d0;
    uVar11 = extraout_d0;
    __cp = extraout_x1_00;
    __req = paVar6;
    paVar8 = local_c0;
    if (iVar4 == -1) {
      uVar11 = 0xfffffffd;
      goto LAB_0a5980a8;
    }
  }
  local_c0 = paVar8;
  if ((param_4 & 1) != 0) {
    local_b8 = 0;
    pcVar5 = (char *)FUN_0a59a130(2,(long)&local_b8 + 4);
    __service = (char *)FUN_0a59a130(10,&local_b8);
    iVar4 = (int)local_b8;
    uVar9 = local_b8 & 0xffffffff;
    uVar10 = (ulong)local_b8._4_4_;
    if ((int)local_b8 == 0 && local_b8._4_4_ == 0) {
                    // WARNING: Subroutine does not return
      abort();
    }
    if (0 < (int)local_b8._4_4_) {
      do {
        getaddrinfo((char *)0x2,pcVar5,(addrinfo *)local_b0,(addrinfo **)0x10);
        FUN_0a54fd58(local_b0 + 0x18,local_b0);
                    // try { // try from 0a597ea4 to 0a597eaf has its CatchHandler @ 0a5980e4
        FUN_0a55e370(param_6,local_b0 + 0x18);
        if ((local_b0[0x18] & 1) != 0) {
                    // WARNING: Subroutine does not return
          abort();
        }
        uVar10 = uVar10 - 1;
        pcVar5 = pcVar5 + 4;
      } while (uVar10 != 0);
    }
    if ((iVar4 != 0) && (0 < iVar4)) {
      do {
        iVar4 = getaddrinfo((char *)0xa,__service,(addrinfo *)(local_b0 + 0x18),(addrinfo **)0x30);
        if (iVar4 != 0) {
          FUN_0a54fd58(local_b0,local_b0 + 0x18);
                    // try { // try from 0a597f30 to 0a597f3b has its CatchHandler @ 0a5980dc
          FUN_0a55e370(param_6,local_b0);
          if ((local_b0[0] & 1) != 0) {
                    // WARNING: Subroutine does not return
            abort();
          }
        }
        uVar9 = uVar9 - 1;
        __service = __service + 0x10;
      } while (uVar9 != 0);
    }
                    // WARNING: Subroutine does not return
    abort();
  }
  __y = (float)uVar11;
  __len = (socklen_t)__pai;
  if (paVar8 != (addrinfo *)0x0) {
    bVar7 = false;
    do {
      uVar1 = paVar8->ai_family;
      if ((uVar1 | 8) == 10) {
        if (uVar1 == 2) {
          pcVar5 = paVar8->ai_canonname + 4;
          __pai = (addrinfo **)0x10;
        }
        else {
          pcVar5 = paVar8->ai_canonname + 8;
          __pai = (addrinfo **)0x30;
        }
        __req = (addrinfo *)(local_b0 + 0x18);
        iVar4 = getaddrinfo((char *)(ulong)uVar1,pcVar5,__req,__pai);
        if (iVar4 == 0) {
          local_b0[0] = 0;
          local_b0._1_5_ = 0;
          local_b0._6_2_ = 0;
          local_b0._8_6_ = 0;
          local_b0._14_2_ = 0;
          local_b0._16_8_ = 0;
                    // try { // try from 0a597fe4 to 0a597fef has its CatchHandler @ 0a5980e0
          uVar11 = FUN_0a55e370(param_6,local_b0);
          __cp = extraout_x1_02;
        }
        else {
          FUN_0a54fd58(local_b0,local_b0 + 0x18);
                    // try { // try from 0a597fcc to 0a597fd7 has its CatchHandler @ 0a5980f8
          uVar11 = FUN_0a55e370(param_6,local_b0);
          __cp = extraout_x1_01;
        }
        if ((local_b0[0] & 1) != 0) {
                    // WARNING: Subroutine does not return
          abort();
        }
        if (!bVar7) {
          if (paVar8->ai_addr == (sockaddr *)0x0) {
            local_b0._8_6_ = 0;
            local_b0[0] = 0;
            local_b0._1_5_ = 0;
            local_b0._6_2_ = 0;
            if ((param_5->ai_flags & 1) != 0) {
                    // WARNING: Subroutine does not return
              abort();
            }
            *(undefined2 *)&param_5->ai_flags = 0;
            param_5->ai_socktype = 0;
            param_5->ai_protocol = 0;
            *(undefined8 *)((long)&param_5->ai_flags + 2) = 0;
            *(undefined8 *)&param_5->ai_addrlen = 0;
            __cp = (void *)0x0;
          }
          else {
            FUN_0a54fd58(local_b0);
            if ((param_5->ai_flags & 1) != 0) {
                    // WARNING: Subroutine does not return
              abort();
            }
            uVar11 = CONCAT26(local_b0._6_2_,CONCAT51(local_b0._1_5_,local_b0[0]));
            *(undefined8 *)&param_5->ai_addrlen = local_b0._16_8_;
            param_5->ai_socktype = local_b0._8_4_;
            param_5->ai_protocol = (int)(CONCAT26(local_b0._14_2_,local_b0._8_6_) >> 0x20);
            param_5->ai_flags = (int)CONCAT51(local_b0._1_5_,local_b0[0]);
            param_5->ai_family = (int)((ulong)uVar11 >> 0x20);
            __cp = extraout_x1_03;
          }
        }
        bVar7 = true;
      }
      __y = (float)uVar11;
      __len = (socklen_t)__pai;
      paVar8 = paVar8->ai_next;
    } while (paVar8 != (addrinfo *)0x0);
  }
  if (local_c0 != (addrinfo *)0x0) {
    inet_ntop((int)local_c0,__cp,(char *)__req,__len);
    __y = extraout_s0;
  }
  bVar2 = (byte)param_5->ai_flags;
  uVar10._0_4_ = param_5->ai_socktype;
  uVar10._4_4_ = param_5->ai_protocol;
  uVar9 = (ulong)(bVar2 >> 1);
  if ((bVar2 & 1) != 0) {
    uVar9 = uVar10;
  }
  if (uVar9 == 0) {
    __y = (float)thunk_FUN_0a62f624(param_5,param_3);
  }
  uVar11 = 0;
LAB_0a5980a8:
  if (*(long *)(lVar3 + 0x28) != local_68) {
                    // WARNING: Subroutine does not return
    atan2f(__y,param_2);
  }
  return uVar11;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a598354
 * Original C line: 12829222
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a598354(undefined1 param_1 [16],float param_2,byte *param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,char *param_7,socklen_t param_8,uint param_9)

{
  long lVar1;
  bool bVar2;
  int iVar3;
  int extraout_w0;
  char *__host;
  undefined8 uVar4;
  byte *pbVar5;
  float __y;
  double __x;
  sockaddr asStack_138 [16];
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  __host = (char *)0x100;
  uVar4 = param_6;
  memmove(asStack_138,(void *)0x0,0x100);
  pbVar5 = *(byte **)(param_3 + 0x10);
  if ((*param_3 & 1) == 0) {
    pbVar5 = param_3 + 1;
  }
  if (*pbVar5 == 0) {
    bVar2 = true;
  }
  else {
    iVar3 = getnameinfo(asStack_138,0x100,__host,(socklen_t)uVar4,param_7,param_8,param_9);
    if (iVar3 == -1) {
      bVar2 = false;
    }
    else {
      log10(__x);
      bVar2 = extraout_w0 == 0;
    }
  }
  __y = (float)FUN_0a597da0(pbVar5,bVar2,param_4,param_6);
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    // WARNING: Subroutine does not return
    atan2f(__y,param_2);
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a598414
 * Original C line: 12829271
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8
FUN_0a598414(undefined1 param_1 [16],float param_2,undefined8 param_3,undefined8 param_4,
            char *param_5,socklen_t param_6,char *param_7,socklen_t param_8,uint param_9)

{
  long lVar1;
  int iVar2;
  undefined8 uVar3;
  float extraout_s0;
  float __y;
  sockaddr asStack_128 [16];
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  iVar2 = getnameinfo(asStack_128,0x100,param_5,param_6,param_7,param_8,param_9);
  if (iVar2 == -1) {
    uVar3 = 0xfffffffd;
    __y = extraout_s0;
  }
  else {
    __y = (float)thunk_FUN_0a62f624(param_3,asStack_128);
    uVar3 = 0;
  }
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    // WARNING: Subroutine does not return
    atan2f(__y,param_2);
  }
  return uVar3;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a59849c
 * Original C line: 12829317
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8 FUN_0a59849c(undefined1 *param_1,uint param_2,uint param_3,uint param_4)

{
  int iVar1;
  char *__name;
  int __oflag;
  uint uVar2;
  
  *param_1 = 0;
  *(undefined4 *)(param_1 + 4) = 0xffffffff;
  *(undefined4 *)(param_1 + 0x18) = 1;
  __name = (char *)0xffffffff;
  if (param_2 < 9) {
    __name = (char *)(ulong)*(uint *)(&DAT_0221d004 + (long)(int)param_2 * 4);
  }
  uVar2 = 0xffffffff;
  if (param_3 < 5) {
    uVar2 = param_3 + 1;
  }
  *(int *)(param_1 + 8) = (int)__name;
  *(uint *)(param_1 + 0xc) = uVar2;
  if ((0x29 < param_4) || ((1L << ((ulong)param_4 & 0x3f) & 0x2000042104fU) == 0)) {
    param_4 = 0xffffffff;
  }
  *(uint *)(param_1 + 0x10) = param_4;
  iVar1 = gethostname(__name,(ulong)uVar2);
  *(int *)(param_1 + 4) = iVar1;
  if (iVar1 == -1) {
    if (((*(int *)(param_1 + 8) != 2) || (*(int *)(param_1 + 0xc) != 3)) ||
       (*(int *)(param_1 + 0x10) != 0)) goto LAB_0a5985a8;
    *(undefined4 *)(param_1 + 0x10) = 4;
    iVar1 = gethostname((char *)0x2,3);
    *(int *)(param_1 + 4) = iVar1;
    if (iVar1 == -1) goto LAB_0a5985a8;
  }
  iVar1 = socket(iVar1,1,2);
  if (iVar1 != -1) {
    *param_1 = 1;
    return 0;
  }
  iVar1 = open((char *)(ulong)*(uint *)(param_1 + 4),__oflag);
  if (iVar1 != -1) {
    return 0xfffffffd;
  }
LAB_0a5985a8:
  FUN_0a5985c8(param_1);
  return 0xfffffffd;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5985c8
 * Original C line: 12829368
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a5985c8(long param_1,fd_set *param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  uint uVar1;
  undefined4 uVar2;
  
  uVar1 = select((int)param_1,param_2,param_3,param_4,param_5);
  uVar2 = FUN_0a57fe6c(*(undefined4 *)(ulong)uVar1);
  FUN_0a5cbe00();
  *(undefined4 *)(param_1 + 0x14) = uVar2;
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5986e0
 * Original C line: 12829461
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8
FUN_0a5986e0(long param_1,undefined8 param_2,undefined8 param_3,void *param_4,socklen_t param_5)

{
  int iVar1;
  void *__ptr;
  undefined8 uVar2;
  int local_24;
  
  local_24 = 0;
  __ptr = (void *)FUN_0a598750(param_2,&local_24);
  iVar1 = setsockopt(*(int *)(param_1 + 4),(int)__ptr,local_24,param_4,param_5);
  free(__ptr);
  uVar2 = 0;
  if (iVar1 == -1) {
    FUN_0a5985c8(param_1);
    uVar2 = 0xfffffffd;
  }
  return uVar2;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5987c4
 * Original C line: 12829506
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8
FUN_0a5987c4(undefined1 param_1 [16],float param_2,long param_3,uint param_4,uint param_5,
            void *param_6,socklen_t param_7)

{
  uint uVar1;
  long lVar2;
  int iVar3;
  undefined8 uVar4;
  float extraout_s0;
  float __y;
  undefined2 local_38;
  ushort local_36;
  uint local_34;
  undefined8 local_30;
  long local_28;
  
  lVar2 = tpidr_el0;
  local_28 = *(long *)(lVar2 + 0x28);
  local_36 = (ushort)(param_5 >> 8) & 0xff | (ushort)((param_5 & 0xff00ff) << 8);
  uVar1 = (param_4 & 0xff00ff00) >> 8 | (param_4 & 0xff00ff) << 8;
  local_34 = uVar1 >> 0x10 | uVar1 << 0x10;
  local_38 = 2;
  local_30 = 0;
  iVar3 = setsockopt(*(int *)(param_3 + 4),(int)&local_38,0x10,param_6,param_7);
  if (iVar3 == -1) {
    __y = (float)FUN_0a5985c8(param_3);
    uVar4 = 0xfffffffd;
  }
  else {
    uVar4 = 0;
    __y = extraout_s0;
  }
  if (*(long *)(lVar2 + 0x28) != local_28) {
                    // WARNING: Subroutine does not return
    atan2f(__y,param_2);
  }
  return uVar4;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a598850
 * Original C line: 12829547
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a598850(undefined4 *param_1,long param_2,undefined8 *param_3,undefined4 param_4,
                 void *param_5,socklen_t param_6)

{
  int iVar1;
  undefined4 uVar2;
  undefined2 local_40;
  ushort local_3e;
  undefined4 local_3c;
  undefined8 local_38;
  undefined8 uStack_30;
  undefined4 local_28;
  
  local_3e = (ushort)((ulong)param_5 >> 8) & 0xff | (ushort)(((uint)param_5 & 0xff00ff) << 8);
  local_3c = 0;
  local_40 = 10;
  uStack_30 = param_3[1];
  local_38 = *param_3;
  local_28 = param_4;
  iVar1 = setsockopt(*(int *)(param_2 + 4),(int)&local_40,0x1c,param_5,param_6);
  uVar2 = 0;
  if (iVar1 == -1) {
    FUN_0a5985c8(param_2);
    uVar2 = 0xfffffffd;
  }
  *param_1 = uVar2;
  FUN_0a59bc30(param_1 + 2);
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5988cc
 * Original C line: 12829582
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined4
FUN_0a5988cc(long param_1,sockaddr *param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  int iVar1;
  uint uVar2;
  undefined4 uVar3;
  fd_set *__readfds;
  undefined4 local_18;
  undefined4 uStack_14;
  
  iVar1 = connect(*(int *)(param_1 + 4),param_2,(socklen_t)param_3);
  if (iVar1 == -1) {
    uVar2 = select(-1,__readfds,param_3,param_4,param_5);
    if (*(int *)(ulong)uVar2 == 4) {
      _local_18 = CONCAT44(4,*(undefined4 *)(param_1 + 4));
      do {
        iVar1 = access((char *)&local_18,1);
        if (iVar1 != -1) {
          iVar1 = bind(*(int *)(param_1 + 4),(sockaddr *)0x1,4);
          if (iVar1 != -1) {
            return 0;
          }
          break;
        }
      } while (*(int *)(ulong)uVar2 == 4);
    }
    FUN_0a5985c8(param_1);
    uVar3 = 0xfffffffd;
  }
  else {
    uVar3 = 0;
  }
  return uVar3;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a598bcc
 * Original C line: 12829769
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8
FUN_0a598bcc(undefined1 param_1 [16],float param_2,long param_3,undefined8 param_4,
            undefined8 param_5,void *param_6,socklen_t *param_7)

{
  long lVar1;
  int iVar2;
  ulong uVar3;
  undefined8 uVar4;
  float extraout_s0;
  float fVar5;
  undefined4 local_140;
  undefined1 auStack_13c [260];
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  memmove(auStack_13c,(void *)0x0,0x102);
  local_140 = 0x102;
  iVar2 = getsockopt(*(int *)(param_3 + 4),(int)auStack_13c,(int)&local_140,param_6,param_7);
  if (iVar2 == -1) {
    fVar5 = (float)FUN_0a5985c8(param_3);
  }
  else {
    uVar3 = FUN_0a598aa4(auStack_13c,local_140,param_4);
    fVar5 = extraout_s0;
    if ((uVar3 & 1) != 0) {
      uVar4 = 0;
      goto LAB_0a598c54;
    }
    *(undefined4 *)(param_3 + 0x14) = 0x273f;
  }
  uVar4 = 0xfffffffd;
LAB_0a598c54:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    // WARNING: Subroutine does not return
    atan2f(fVar5,param_2);
  }
  return uVar4;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a598c7c
 * Original C line: 12829811
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8 FUN_0a598c7c(long param_1,sockaddr *param_2,socklen_t *param_3)

{
  int iVar1;
  undefined8 uVar2;
  
  iVar1 = getpeername(*(int *)(param_1 + 4),param_2,param_3);
  if (iVar1 == -1) {
    FUN_0a5985c8(param_1);
    uVar2 = 0xfffffffd;
  }
  else {
    uVar2 = 0;
  }
  return uVar2;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a598d04
 * Original C line: 12829853
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a598d04(long param_1,long *param_2,undefined8 param_3,fd_set *param_4,timeval *param_5)

{
  int iVar1;
  uint uVar2;
  long lVar3;
  fd_set *__readfds;
  fd_set *__writefds;
  
  *param_2 = 0;
  while( true ) {
    __writefds = (fd_set *)0x0;
    iVar1 = shutdown(*(int *)(param_1 + 4),0);
    if (iVar1 != -1) break;
    uVar2 = select(-1,__readfds,__writefds,param_4,param_5);
    if (*(int *)(ulong)uVar2 != 4) {
      FUN_0a5985c8(param_1);
      return -3;
    }
  }
  lVar3 = thunk_FUN_0a62d3fc(0x10);
                    // try { // try from 0a598d68 to 0a598d6b has its CatchHandler @ 0a598dbc
  FUN_0a574370(lVar3,*(undefined8 *)(param_1 + 0x20));
  *param_2 = lVar3;
  iVar1 = FUN_0a574418(lVar3,(long)iVar1,*(undefined4 *)(param_1 + 8),*(undefined4 *)(param_1 + 0xc)
                       ,*(undefined4 *)(param_1 + 0x10));
  if (iVar1 == 0) {
    return 0;
  }
  if (*param_2 != 0) {
    FUN_0a5743c0(*param_2);
                    // WARNING: Subroutine does not return
    abort();
  }
  *param_2 = 0;
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a598dd0
 * Original C line: 12829894
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8
FUN_0a598dd0(long param_1,undefined8 param_2,undefined8 param_3,fd_set *param_4,timeval *param_5)

{
  uint __fd;
  int iVar1;
  uint uVar2;
  fd_set *__readfds;
  fd_set *__writefds;
  
  __writefds = (fd_set *)(ulong)*(uint *)(param_1 + 0x10);
  __fd = gethostname((char *)(ulong)*(uint *)(param_1 + 8),(ulong)*(uint *)(param_1 + 0xc));
  if (__fd != 0xffffffff) {
    do {
      iVar1 = accept(__fd,(sockaddr *)(ulong)*(uint *)(param_1 + 4),(socklen_t *)__writefds);
      if (iVar1 != -1) {
        open((char *)(ulong)__fd,(int)__readfds);
        return 0;
      }
      uVar2 = select(-1,__readfds,__writefds,param_4,param_5);
    } while (*(int *)(ulong)uVar2 == 0xb);
  }
  FUN_0a5985c8(param_1);
  return 0xfffffffd;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a598f38
 * Original C line: 12829977
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8 FUN_0a598f38(long param_1,void *param_2,int param_3,uint param_4,timeval *param_5)

{
  uint uVar1;
  ssize_t sVar2;
  fd_set *__readfds;
  fd_set *__writefds;
  fd_set *__exceptfds;
  timeval *__timeout;
  
  *(undefined4 *)&param_5->tv_sec = 0;
  if (param_4 == 0) {
    param_4 = 0;
  }
  else {
    if ((param_4 & 0xffff7fe8) != 0) {
      *(undefined4 *)(param_1 + 0x14) = 0x273d;
      return 0xfffffffd;
    }
    param_4 = param_4 & 0x8007;
  }
  __timeout = param_5;
  do {
    __exceptfds = (fd_set *)(ulong)param_4;
    __writefds = (fd_set *)(long)param_3;
    sVar2 = send(*(int *)(param_1 + 4),param_2,(size_t)(long)param_3,param_4);
    if ((int)sVar2 != -1) {
      *(int *)&param_5->tv_sec = (int)sVar2;
      return 0;
    }
    uVar1 = select(-1,__readfds,__writefds,__exceptfds,__timeout);
  } while (*(int *)(ulong)uVar1 == 4);
  FUN_0a5985c8(param_1);
  return 0xfffffffd;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a598fdc
 * Original C line: 12830015
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8 FUN_0a598fdc(long param_1,long param_2,uint param_3,fd_set *param_4,ulong param_5)

{
  ulong uVar1;
  int iVar2;
  uint uVar3;
  long extraout_x0;
  fd_set *__readfds;
  fd_set *__writefds;
  uint uVar4;
  undefined4 uVar5;
  ulong uVar6;
  ulong *puVar7;
  ulong *puVar8;
  ulong uVar9;
  uint uVar10;
  undefined8 local_70;
  undefined8 uStack_68;
  undefined8 local_60;
  long lStack_58;
  undefined8 uStack_50;
  undefined8 uStack_48;
  undefined8 local_40;
  
  uVar5 = (undefined4)(param_5 >> 0x20);
  uVar4 = (uint)param_5;
  if (uVar4 == 0) {
    uVar10 = 0;
  }
  else {
    if ((param_5 & 0xffff7fe8) != 0) {
      *(undefined4 *)(param_1 + 0x14) = 0x273d;
      return 0xfffffffd;
    }
    uVar10 = uVar4 & 0x8007;
  }
  lStack_58 = (long)(int)param_3;
  local_40 = 0;
  local_60 = 0;
  uStack_48 = 0;
  uStack_50 = 0;
  uStack_68 = 0;
  local_70 = 0;
  free((void *)(-(ulong)(param_3 >> 0x1f) & 0xfffffff000000000 | (ulong)param_3 << 4));
  if (0 < (int)param_3) {
    uVar6 = (ulong)param_3;
    puVar7 = (ulong *)(extraout_x0 + 8);
    puVar8 = (ulong *)(param_2 + 8);
    do {
      uVar9 = *puVar8;
      uVar1 = puVar8[-1];
      uVar6 = uVar6 - 1;
      puVar8 = puVar8 + 2;
      puVar7[-1] = uVar9;
      *puVar7 = (ulong)(uint)uVar1;
      puVar7 = puVar7 + 2;
    } while (uVar6 != 0);
  }
  do {
    __writefds = (fd_set *)(ulong)uVar10;
    iVar2 = dup2(*(int *)(param_1 + 4),(int)&local_70);
    if (iVar2 != -1) {
                    // WARNING: Subroutine does not return
      abort();
    }
    uVar3 = select(-1,__readfds,__writefds,param_4,(timeval *)CONCAT44(uVar5,uVar4));
  } while (*(int *)(ulong)uVar3 == 4);
                    // WARNING: Subroutine does not return
  abort();
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5990e8
 * Original C line: 12830088
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8 FUN_0a5990e8(long param_1,long param_2,uint param_3,fd_set *param_4,ulong param_5)

{
  ulong uVar1;
  uint uVar2;
  uint uVar3;
  long extraout_x0;
  ssize_t sVar4;
  fd_set *__readfds;
  fd_set *__writefds;
  undefined4 uVar5;
  ulong uVar6;
  ulong *puVar7;
  ulong *puVar8;
  ulong uVar9;
  uint __flags;
  msghdr local_70;
  
  uVar5 = (undefined4)(param_5 >> 0x20);
  uVar3 = (uint)param_5;
  if (uVar3 == 0) {
    __flags = 0;
  }
  else {
    if ((param_5 & 0xffff7fe8) != 0) {
      *(undefined4 *)(param_1 + 0x14) = 0x273d;
      return 0xfffffffd;
    }
    __flags = uVar3 & 0x8007;
  }
  local_70.msg_iovlen = (size_t)(int)param_3;
  local_70.msg_flags = 0;
  local_70._52_4_ = 0;
  local_70.msg_iov = (iovec *)0x0;
  local_70.msg_controllen = 0;
  local_70.msg_control = (void *)0x0;
  local_70.msg_namelen = 0;
  local_70._12_4_ = 0;
  local_70.msg_name = (void *)0x0;
  free((void *)(-(ulong)(param_3 >> 0x1f) & 0xfffffff000000000 | (ulong)param_3 << 4));
  if (0 < (int)param_3) {
    uVar6 = (ulong)param_3;
    puVar7 = (ulong *)(extraout_x0 + 8);
    puVar8 = (ulong *)(param_2 + 8);
    do {
      uVar9 = *puVar8;
      uVar1 = puVar8[-1];
      uVar6 = uVar6 - 1;
      puVar8 = puVar8 + 2;
      puVar7[-1] = uVar9;
      *puVar7 = (ulong)(uint)uVar1;
      puVar7 = puVar7 + 2;
    } while (uVar6 != 0);
  }
  do {
    __writefds = (fd_set *)(ulong)__flags;
    sVar4 = sendmsg(*(int *)(param_1 + 4),&local_70,__flags);
    if ((int)sVar4 != -1) {
      if (((int)sVar4 != 0) || (*(int *)(param_1 + 0x18) == 1)) {
                    // WARNING: Subroutine does not return
        abort();
      }
      uVar3 = select(0,__readfds,__writefds,param_4,(timeval *)CONCAT44(uVar5,uVar3));
      *(undefined4 *)(ulong)uVar3 = 4;
      break;
    }
    uVar2 = select(-1,__readfds,__writefds,param_4,(timeval *)CONCAT44(uVar5,uVar3));
  } while (*(int *)(ulong)uVar2 == 4);
                    // WARNING: Subroutine does not return
  abort();
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a59974c
 * Original C line: 12830457
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a59974c(int param_1,sockaddr *param_2,undefined4 *param_3,undefined4 *param_4)

{
  int __fd;
  int iVar1;
  undefined4 uVar2;
  ulong uVar3;
  ulong uVar4;
  uint *unaff_x19;
  long unaff_x20;
  int unaff_w23;
  int in_stack_00000000;
  ulong in_stack_00000008;
  ulong in_stack_00000018;
  
  iVar1 = (int)param_2;
  if (0x28 < param_1) {
    if (param_1 == 0x29) {
      __fd = -1;
      *param_3 = 0x29;
      switch(iVar1) {
      case 9:
        uVar2 = 0x11;
        break;
      case 10:
switchD_0a599880_caseD_3:
        uVar2 = 0x12;
        break;
      case 0xb:
switchD_0a599880_caseD_2:
        uVar2 = 0x13;
        break;
      case 0xc:
        uVar2 = 0x14;
        break;
      case 0xd:
        uVar2 = 0x15;
        break;
      case 0xe:
      case 0xf:
      case 0x10:
      case 0x11:
      case 0x12:
        goto switchD_0a599808_caseD_5;
      default:
        if (iVar1 != 0x1b) {
          return -1;
        }
      case 0x13:
        uVar2 = 0x1a;
      }
    }
    else {
      if (param_1 != 0xffff) {
        return -1;
      }
      __fd = -1;
      *param_3 = 1;
      if (iVar1 < 0x100) {
        if (iVar1 < 0x10) {
          switch(iVar1) {
          case 1:
            goto switchD_0a599808_caseD_3;
          case 2:
            uVar2 = 0x1e;
            break;
          case 3:
          case 5:
          case 6:
          case 7:
            goto switchD_0a599808_caseD_5;
          case 8:
            uVar2 = 9;
            break;
          default:
            if (iVar1 == -0x81) goto LAB_0a599960;
            if (iVar1 != -5) {
              return -1;
            }
          case 4:
switchD_0a599808_caseD_4:
            uVar2 = 2;
          }
        }
        else if (iVar1 < 0x40) {
          if (iVar1 == 0x10) {
            uVar2 = 5;
          }
          else {
            if (iVar1 != 0x20) {
              return -1;
            }
            uVar2 = 6;
          }
        }
        else {
          if (iVar1 == 0x40) goto LAB_0a59996c;
          if (iVar1 != 0x80) {
            return -1;
          }
LAB_0a599960:
          uVar2 = 0xd;
        }
      }
      else {
        uVar3 = (ulong)(iVar1 - 0x1001U);
        if (iVar1 - 0x1001U < 8) {
          uVar4 = (ulong)(&switchD_0a599880::switchdataD_0221cffc)[uVar3];
          iVar1 = 0x221cffc;
          switch(uVar3) {
          case 0:
            uVar2 = 7;
            break;
          case 1:
            uVar2 = 8;
            break;
          case 2:
            goto switchD_0a599880_caseD_2;
          case 3:
            goto switchD_0a599880_caseD_3;
          case 7:
            param_3 = (undefined4 *)(in_stack_00000018 & 0xffffffff);
            __fd = *(int *)(unaff_x20 + 4);
            param_2 = (sockaddr *)(in_stack_00000018 >> 0x20);
          case 6:
            __fd = bind(__fd,param_2,(socklen_t)param_3);
            uVar4 = 0x9ba5e353f7cf;
            uVar3 = in_stack_00000008;
          case 5:
            uVar3 = SUB168(SEXT816((long)uVar3) * SEXT816((long)(uVar4 | 0x20c4000000000000)),8);
            iVar1 = in_stack_00000000;
          case 4:
            *unaff_x19 = ((int)(uVar3 >> 7) - (int)((long)uVar3 >> 0x3f)) + iVar1 * 1000;
            if (__fd == -1) {
              FUN_0a5985c8();
              iVar1 = -3;
            }
            else {
              iVar1 = 0;
              if (unaff_w23 != 0) {
                *unaff_x19 = (uint)(*unaff_x19 == 0);
              }
            }
            return iVar1;
          }
        }
        else {
          if (iVar1 == 0x100) goto switchD_0a599808_caseD_e;
          if (iVar1 != 0x7fffffff) {
            return -1;
          }
LAB_0a59996c:
          uVar2 = 0x80;
        }
      }
    }
    goto LAB_0a5999c8;
  }
  if (param_1 == 0) {
    __fd = -1;
    *param_3 = 0;
    switch(iVar1) {
    case 1:
      uVar2 = 4;
      break;
    case 2:
      uVar2 = 3;
      break;
    case 3:
      goto switchD_0a599808_caseD_3;
    case 4:
      goto switchD_0a599808_caseD_4;
    default:
      goto switchD_0a599808_caseD_5;
    case 9:
      uVar2 = 0x20;
      break;
    case 10:
      uVar2 = 0x21;
      break;
    case 0xb:
      uVar2 = 0x22;
      break;
    case 0xc:
      uVar2 = 0x23;
      break;
    case 0xd:
      uVar2 = 0x24;
      break;
    case 0xe:
switchD_0a599808_caseD_e:
      uVar2 = 10;
    }
  }
  else {
    if (param_1 != 6) {
      return -1;
    }
    *param_3 = 6;
    if (iVar1 != 1) {
      return -1;
    }
switchD_0a599808_caseD_3:
    uVar2 = 1;
  }
LAB_0a5999c8:
  __fd = 0;
  *param_4 = uVar2;
switchD_0a599808_caseD_5:
  return __fd;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5999d0
 * Original C line: 12830671
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8 FUN_0a5999d0(long param_1,int param_2,int param_3,uint *param_4,undefined4 *param_5)

{
  int iVar1;
  sockaddr *__addr;
  uint local_50;
  undefined4 local_4c;
  long local_48;
  undefined8 local_38;
  
  local_38 = 0;
  if (param_2 != 0xffff || param_3 != -5) {
    iVar1 = FUN_0a59974c(param_2,param_3,(long)&local_38 + 4,&local_38);
    if (iVar1 == -1) {
      *(undefined4 *)(param_1 + 0x14) = 0x273a;
      return 0xfffffffd;
    }
    if (param_3 - 0x1005U < 2) {
      iVar1 = bind(*(int *)(param_1 + 4),(sockaddr *)(ulong)local_38._4_4_,(socklen_t)local_38);
      *param_4 = ((int)(SUB168(SEXT816(local_48) * SEXT816(0x20c49ba5e353f7cf),8) >> 7) -
                 (SUB164(SEXT816(local_48) * SEXT816(0x20c49ba5e353f7cf),0xc) >> 0x1f)) +
                 local_50 * 1000;
      goto LAB_0a599a30;
    }
    if (param_3 == -0x81) {
      iVar1 = bind(*(int *)(param_1 + 4),(sockaddr *)(ulong)local_38._4_4_,(socklen_t)local_38);
      *param_4 = (uint)(local_50 == 0);
      goto LAB_0a599a30;
    }
    if (param_3 == 0x80) {
      iVar1 = bind(*(int *)(param_1 + 4),(sockaddr *)(ulong)local_38._4_4_,(socklen_t)local_38);
      *param_4 = local_50;
      *param_5 = local_4c;
      goto LAB_0a599a30;
    }
    __addr = (sockaddr *)(ulong)local_38._4_4_;
  }
  else {
    __addr = (sockaddr *)0x1;
    local_38._0_4_ = 2;
    local_38 = 0x100000002;
  }
  iVar1 = bind(*(int *)(param_1 + 4),__addr,(socklen_t)local_38);
LAB_0a599a30:
  if (iVar1 == -1) {
    FUN_0a5985c8(param_1);
    return 0xfffffffd;
  }
  if (param_2 != 0xffff || param_3 != -5) {
    return 0;
  }
  *param_4 = (uint)(*param_4 == 0);
  return 0;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a599df8
 * Original C line: 12830865
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8 FUN_0a599df8(long param_1,int param_2,int param_3)

{
  int iVar1;
  undefined8 uVar2;
  int local_44;
  
  iVar1 = socket(*(int *)(param_1 + 4),param_2,param_3);
  if (iVar1 == -1) {
    FUN_0a5985c8(param_1);
    uVar2 = 0xfffffffd;
  }
  else {
    uVar2 = 0;
    if ((param_2 == 1) && (param_3 == 2)) {
      iVar1 = bind(*(int *)(param_1 + 4),(sockaddr *)0x1,3);
      if ((iVar1 == 0) && (local_44 == 2)) {
        socket(*(int *)(param_1 + 4),1,0xf);
      }
      uVar2 = 0;
    }
  }
  return uVar2;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a59bca4
 * Original C line: 12832513
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a59bca4(float param_1,float param_2,long param_3,undefined8 param_4,undefined8 param_5,
                 undefined8 param_6,undefined8 param_7,undefined8 param_8,undefined8 param_9,
                 undefined8 param_10)

{
  long lVar1;
  undefined1 *puVar2;
  undefined1 auStack_14b0 [8];
  undefined8 local_14a8;
  undefined8 uStack_14a0;
  undefined8 local_1498;
  undefined8 uStack_1490;
  undefined8 local_1488;
  undefined8 uStack_1480;
  undefined8 local_1478;
  undefined1 *local_1470;
  undefined1 **ppuStack_1468;
  undefined1 *puStack_1460;
  undefined8 uStack_1458;
  char local_1428 [5120];
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  local_14a8 = param_4;
  uStack_14a0 = param_5;
  local_1498 = param_6;
  uStack_1490 = param_7;
  local_1488 = param_8;
  uStack_1480 = param_9;
  local_1478 = param_10;
  if (param_3 != 0) {
    builtin_strncpy(local_1428 + 8,"<redacted-string>",4);
    puVar2 = auStack_14b0;
    ppuStack_1468 = &local_1470;
    builtin_strncpy(local_1428,"<redacted-string>",8);
    uStack_1458 = 0xffffff80ffffffc8;
    local_1470 = (undefined1 *)register0x00000008;
    puStack_1460 = puVar2;
    recvmsg((int)local_1428 + 0xc,(msghdr *)0x13f4,(int)param_3);
    param_2 = SUB84(puVar2,0);
    param_1 = (float)(*(code *)PTR_FUN_0b1cd5a0)(local_1428);
  }
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    // WARNING: Subroutine does not return
    atan2f(param_1,param_2);
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5a3e24
 * Original C line: 12839459
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a5a3e24(ulong *param_1,int param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8,
                 undefined8 param_9)

{
  msghdr *pmVar1;
  char cVar2;
  uint __fd;
  ulong uVar3;
  ulong uVar4;
  ssize_t sVar5;
  undefined1 *puVar6;
  undefined8 local_120;
  undefined8 uStack_118;
  undefined8 local_110;
  undefined8 uStack_108;
  undefined8 local_100;
  undefined8 uStack_f8;
  undefined8 local_f0;
  undefined1 local_e8;
  undefined1 uStack_e7;
  undefined6 uStack_e6;
  msghdr *pmStack_e0;
  ulong local_d8;
  undefined1 *local_d0;
  undefined1 *puStack_c8;
  undefined8 *puStack_c0;
  undefined8 uStack_b8;
  ulong local_70;
  msghdr *pmStack_68;
  ulong local_60;
  undefined1 auStack_24 [4];
  
  local_70 = 0;
  pmStack_68 = (msghdr *)0x0;
  local_60 = 0;
  local_120 = param_3;
  uStack_118 = param_4;
  local_110 = param_5;
  uStack_108 = param_6;
  local_100 = param_7;
  uStack_f8 = param_8;
  local_f0 = param_9;
  sVar5 = recvmsg((int)auStack_24,(msghdr *)0x0,param_2);
  if ((int)sVar5 == -1) {
    FUN_0a54fd58(param_1,0);
    goto LAB_0a5a3fd8;
  }
                    // try { // try from 0a5a3eb4 to 0a5a3f57 has its CatchHandler @ 0a5a4004
  thunk_FUN_0a62fba8(&local_70,(long)((int)sVar5 + 1),0);
  puStack_c8 = &local_e8;
  puStack_c0 = &local_120;
  pmVar1 = (msghdr *)(local_70 >> 1 & 0x7f);
  __fd = (uint)&local_70 | 1;
  if ((local_70 & 1) != 0) {
    pmVar1 = pmStack_68;
    __fd = (uint)local_60;
  }
  uStack_b8 = 0xffffff80ffffffc8;
  local_d0 = (undefined1 *)register0x00000008;
  sVar5 = recvmsg(__fd,pmVar1,param_2);
  if ((int)sVar5 == -1) {
                    // try { // try from 0a5a3f5c to 0a5a3f67 has its CatchHandler @ 0a5a4000
    FUN_0a54fd58(param_1,0);
    goto LAB_0a5a3fd8;
  }
  if ((local_70 & 1) == 0) {
    if (1 < (byte)local_70) {
      puVar6 = (undefined1 *)((ulong)((byte)local_70 >> 1) - 1);
      cVar2 = puVar6[(long)&local_70 + 1];
joined_r0x0a5a3f80:
      if (cVar2 == '\0') {
                    // try { // try from 0a5a3f88 to 0a5a3f9b has its CatchHandler @ 0a5a3ffc
        thunk_FUN_0a62ec40(&local_e8,&local_70,0,puVar6,&local_70);
        if ((local_70 & 1) != 0) {
                    // WARNING: Subroutine does not return
          abort();
        }
        local_70 = CONCAT62(uStack_e6,CONCAT11(uStack_e7,local_e8));
        uStack_e7 = 0;
        local_60 = local_d8;
        pmStack_68 = pmStack_e0;
      }
    }
  }
  else if (pmStack_68 != (msghdr *)0x0) {
    puVar6 = &pmStack_68[-1].field_0x37;
    cVar2 = puVar6[local_60];
    goto joined_r0x0a5a3f80;
  }
  uVar4 = local_60;
  pmVar1 = pmStack_68;
  uVar3 = local_70;
  pmStack_68 = (msghdr *)0x0;
  local_60 = 0;
  local_70 = 0;
  param_1[2] = uVar4;
  param_1[1] = (ulong)pmVar1;
  *param_1 = uVar3;
LAB_0a5a3fd8:
  if ((local_70 & 1) != 0) {
                    // WARNING: Subroutine does not return
    abort();
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5a8460
 * Original C line: 12842908
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
char * FUN_0a5a8460(char *param_1,int param_2,fd_set *param_3,undefined8 param_4,ulong param_5,
                   int *param_6)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  ulong uVar4;
  char *pcVar5;
  int extraout_w1;
  fd_set *__readfds;
  fd_set *__readfds_00;
  fd_set *__readfds_01;
  fd_set *__writefds;
  undefined4 uVar6;
  undefined4 uVar7;
  undefined4 uVar8;
  undefined4 uVar9;
  undefined4 uVar10;
  undefined4 uVar11;
  char *pcVar12;
  undefined1 auVar13 [12];
  undefined8 local_e0;
  undefined8 uStack_d8;
  uint local_d0;
  char *pcStack_b0;
  undefined1 auStack_58 [8];
  
  uVar11 = (undefined4)(param_5 >> 0x20);
  uVar10 = (undefined4)param_5;
  uVar8 = (undefined4)((ulong)param_4 >> 0x20);
  uVar7 = (undefined4)param_4;
  switch(param_2 + -1) {
  case 1:
    param_1 = (char *)0x0;
    *param_6 = param_2 + -1;
  case 3:
  case 5:
    break;
  case 4:
    iVar1 = rmdir(param_1);
    if (iVar1 == -1) {
      uVar3 = select(-1,__readfds_01,param_3,(fd_set *)CONCAT44(uVar8,uVar7),
                     (timeval *)CONCAT44(uVar11,uVar10));
      iVar1 = FUN_0a57ffac(*(undefined4 *)(ulong)uVar3);
      *param_6 = iVar1;
      return (char *)0xffffffffffffffff;
    }
  case 2:
    *param_6 = 0;
    param_1 = pcStack_b0;
  case 0:
    break;
  default:
    uVar3 = 0x1b6;
    if ((param_5 & 1) != 0) {
      uVar3 = 0x180;
    }
    __writefds = (fd_set *)(ulong)uVar3;
    uVar6 = uVar7;
    uVar9 = uVar10;
    uVar4 = lrand48();
    if ((int)uVar4 == -1) {
      uVar2 = select(-1,__readfds,__writefds,(fd_set *)CONCAT44(uVar8,uVar6),
                     (timeval *)CONCAT44(uVar11,uVar9));
      iVar1 = *(int *)(ulong)uVar2;
      if (iVar1 == 0x15) {
        __writefds = (fd_set *)(ulong)uVar3;
        uVar4 = lrand48();
        if ((int)uVar4 != -1) goto LAB_0a5a8524;
        iVar1 = *(int *)(ulong)uVar2;
      }
      iVar1 = FUN_0a580060(param_1,iVar1);
      *param_6 = iVar1;
    }
    else {
LAB_0a5a8524:
      iVar1 = rmdir((char *)(uVar4 & 0xffffffff));
      if (iVar1 == -1) {
        uVar3 = select(-1,__readfds_00,__writefds,(fd_set *)CONCAT44(uVar8,uVar6),
                       (timeval *)CONCAT44(uVar11,uVar9));
        iVar1 = FUN_0a57ffac(*(undefined4 *)(ulong)uVar3);
        *param_6 = iVar1;
        iVar1 = extraout_w1;
      }
      else {
        auVar13 = FUN_0a5a83a8(&local_e0,uVar7,(ulong)param_3 & 0xffffffff);
        iVar1 = auVar13._8_4_;
        if ((auVar13._0_8_ & 1) != 0) {
          pcVar5 = (char *)thunk_FUN_0a62d3fc(0x50);
          pcVar12 = pcVar5 + 4;
          pcVar5[0xc] = '\0';
          pcVar5[0xd] = '\0';
          pcVar5[0xe] = '\0';
          pcVar5[0xf] = '\0';
          pcVar5[0x10] = '\0';
          pcVar5[0x11] = '\0';
          pcVar5[0x12] = '\0';
          pcVar5[0x13] = '\0';
          pcVar12[0] = '\0';
          pcVar12[1] = '\0';
          pcVar12[2] = '\0';
          pcVar12[3] = '\0';
          pcVar12[4] = '\0';
          pcVar12[5] = '\0';
          pcVar12[6] = '\0';
          pcVar12[7] = '\0';
          pcVar5[0x1c] = '\0';
          pcVar5[0x1d] = '\0';
          pcVar5[0x1e] = '\0';
          pcVar5[0x1f] = '\0';
          pcVar5[0x20] = '\0';
          pcVar5[0x21] = '\0';
          pcVar5[0x22] = '\0';
          pcVar5[0x23] = '\0';
          pcVar5[0x14] = '\0';
          pcVar5[0x15] = '\0';
          pcVar5[0x16] = '\0';
          pcVar5[0x17] = '\0';
          pcVar5[0x18] = '\0';
          pcVar5[0x19] = '\0';
          pcVar5[0x1a] = '\0';
          pcVar5[0x1b] = '\0';
          pcVar5[0x25] = '\0';
          pcVar5[0x26] = '\0';
          pcVar5[0x27] = '\0';
          pcVar5[0x28] = '\0';
          pcVar5[0x29] = '\0';
          pcVar5[0x2a] = '\0';
          pcVar5[0x2b] = '\0';
          pcVar5[0x2c] = '\0';
          pcVar5[0x1d] = '\0';
          pcVar5[0x1e] = '\0';
          pcVar5[0x1f] = '\0';
          pcVar5[0x20] = '\0';
          pcVar5[0x21] = '\0';
          pcVar5[0x22] = '\0';
          pcVar5[0x23] = '\0';
          pcVar5[0x24] = '\0';
          pcVar5[0x38] = '\0';
          pcVar5[0x39] = '\0';
          pcVar5[0x3a] = '\0';
          pcVar5[0x3b] = '\0';
          pcVar5[0x3c] = '\0';
          pcVar5[0x3d] = '\0';
          pcVar5[0x3e] = '\0';
          pcVar5[0x3f] = '\0';
          pcVar5[0x30] = '\0';
          pcVar5[0x31] = '\0';
          pcVar5[0x32] = '\0';
          pcVar5[0x33] = '\0';
          pcVar5[0x34] = '\0';
          pcVar5[0x35] = '\0';
          pcVar5[0x36] = '\0';
          pcVar5[0x37] = '\0';
          pcVar5[0x48] = '\0';
          pcVar5[0x49] = '\0';
          pcVar5[0x4a] = '\0';
          pcVar5[0x4b] = '\0';
          pcVar5[0x4c] = '\0';
          pcVar5[0x4d] = '\0';
          pcVar5[0x4e] = '\0';
          pcVar5[0x4f] = '\0';
          pcVar5[0x40] = '\0';
          pcVar5[0x41] = '\0';
          pcVar5[0x42] = '\0';
          pcVar5[0x43] = '\0';
          pcVar5[0x44] = '\0';
          pcVar5[0x45] = '\0';
          pcVar5[0x46] = '\0';
          pcVar5[0x47] = '\0';
          *(int *)pcVar5 = (int)uVar4;
          thunk_FUN_0a62f87c(pcVar5 + 8,param_1);
          *(undefined4 *)(pcVar5 + 0x24) = uVar7;
          *(int *)(pcVar5 + 0x28) = (int)param_3;
          *(undefined4 *)(pcVar5 + 0x20) = uVar10;
          *(undefined8 *)(pcVar5 + 0x38) = uStack_d8;
          *(undefined8 *)(pcVar5 + 0x30) = local_e0;
          FUN_0a5516f0(auStack_58,&DAT_0b205270);
          if (_DAT_0b2052c0 == (char *)0x0) {
            _DAT_0b2052c0 = pcVar5;
          }
          else {
            *(char **)((long)_DAT_0b205468 + 0x48) = pcVar5;
            *(char **)(pcVar5 + 0x40) = _DAT_0b205468;
          }
          _DAT_0b205468 = pcVar5;
          FUN_0a551888(auStack_58);
          if ((local_d0 & 0xf000) == 0x1000) {
            uVar7 = 3;
          }
          else if ((local_d0 & 0xf000) == 0x2000) {
            uVar7 = 2;
          }
          else {
            uVar7 = 1;
          }
          *(undefined4 *)pcVar12 = uVar7;
          *param_6 = 0;
          return pcVar5;
        }
        *param_6 = 0x20;
      }
      open((char *)(uVar4 & 0xffffffff),iVar1);
    }
    return (char *)0xffffffffffffffff;
  }
  return param_1;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5a8774
 * Original C line: 12843167
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8
FUN_0a5a8774(uint *param_1,undefined4 *param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  int iVar1;
  uint uVar2;
  undefined4 uVar3;
  fd_set *__readfds;
  undefined8 local_60;
  
  if (param_1[1] == 1) {
    iVar1 = rmdir((char *)(ulong)*param_1);
    if (iVar1 == -1) {
      uVar2 = select(-1,__readfds,param_3,param_4,param_5);
      uVar3 = FUN_0a57ffac(*(undefined4 *)(ulong)uVar2);
      *param_2 = uVar3;
      local_60 = 0xffffffffffffffff;
    }
    else {
      *param_2 = 0;
    }
  }
  else {
    local_60 = 0;
    *param_2 = 6;
  }
  return local_60;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5a87dc
 * Original C line: 12843197
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
bool FUN_0a5a87dc(int *param_1,__off_t param_2,undefined4 *param_3,fd_set *param_4,timeval *param_5)

{
  int iVar1;
  bool bVar2;
  uint uVar3;
  undefined4 uVar4;
  uint uVar5;
  __off_t _Var6;
  fd_set *extraout_x1;
  fd_set *extraout_x1_00;
  fd_set *__readfds;
  fd_set *__readfds_00;
  fd_set *__writefds;
  fd_set *pfVar7;
  
  if (param_1[1] != 1) {
    bVar2 = false;
    uVar4 = 6;
    goto LAB_0a5a8878;
  }
  __writefds = (fd_set *)0x1;
  uVar3 = isatty(*param_1);
  pfVar7 = extraout_x1;
  if ((ulong)uVar3 == 0xffffffffffffffff) {
LAB_0a5a8868:
    uVar3 = select(uVar3,pfVar7,__writefds,param_4,param_5);
    iVar1 = *(int *)(ulong)uVar3;
  }
  else {
    __writefds = (fd_set *)0x0;
    uVar3 = isatty(*param_1);
    pfVar7 = extraout_x1_00;
    if ((ulong)uVar3 == 0xffffffffffffffff) goto LAB_0a5a8868;
    do {
      _Var6 = lseek(*param_1,param_2,(int)__writefds);
      if ((int)_Var6 != -1) {
        pfVar7 = (fd_set *)0x0;
        uVar3 = isatty(*param_1);
        uVar4 = 0;
        if ((ulong)uVar3 == 0xffffffffffffffff) {
          uVar5 = select(0,__readfds_00,pfVar7,param_4,param_5);
          uVar4 = FUN_0a57ffac(*(undefined4 *)(ulong)uVar5);
        }
        bVar2 = (ulong)uVar3 != 0xffffffffffffffff;
        goto LAB_0a5a8878;
      }
      uVar3 = select(-1,__readfds,__writefds,param_4,param_5);
      iVar1 = *(int *)(ulong)uVar3;
    } while (iVar1 == 4);
  }
  uVar4 = FUN_0a57ffac(iVar1);
  bVar2 = false;
LAB_0a5a8878:
  *param_3 = uVar4;
  return bVar2;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5a88c8
 * Original C line: 12843257
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
ulong FUN_0a5a88c8(int *param_1,undefined8 param_2,undefined8 param_3,fd_set *param_4,
                  timeval *param_5)

{
  uint __nfds;
  uint uVar1;
  undefined4 uVar2;
  ulong uVar3;
  fd_set *__readfds;
  fd_set *__exceptfds;
  
  uVar2 = (undefined4)((ulong)param_3 >> 0x20);
  uVar1 = (uint)param_3;
  if (param_1[1] == 1) {
    if (uVar1 < 3) {
      __exceptfds = param_4;
      __nfds = isatty(*param_1);
      uVar3 = (ulong)__nfds;
      if (uVar3 == 0xffffffffffffffff) {
        uVar1 = select(__nfds,__readfds,(fd_set *)CONCAT44(uVar2,uVar1),__exceptfds,param_5);
        uVar2 = FUN_0a57ffac(*(undefined4 *)(ulong)uVar1);
        uVar3 = 0xffffffffffffffff;
      }
      else {
        uVar2 = 0;
      }
    }
    else {
      uVar3 = 0xffffffffffffffff;
      uVar2 = 0x57;
    }
  }
  else {
    uVar3 = 0;
    uVar2 = 6;
  }
  *(undefined4 *)param_4->fds_bits = uVar2;
  return uVar3;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5a8934
 * Original C line: 12843299
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a5a8934(int *param_1,timespec *param_2,int param_3,fd_set *param_4,timeval *param_5)

{
  int iVar1;
  uint uVar2;
  undefined4 uVar3;
  fd_set *__readfds;
  fd_set *__writefds;
  fd_set *__exceptfds;
  
  if ((long)param_1 + 1U < 2) {
    uVar3 = 6;
  }
  else if ((*(byte *)(param_1 + 10) & 1) == 0) {
    uVar3 = 5;
  }
  else {
    __exceptfds = param_4;
    do {
      __writefds = (fd_set *)(long)param_3;
      iVar1 = futimens(*param_1,param_2);
      if (iVar1 != -1) {
        return iVar1;
      }
      uVar2 = select(-1,__readfds,__writefds,__exceptfds,param_5);
    } while (*(int *)(ulong)uVar2 == 4);
    uVar3 = FUN_0a57ffac();
  }
  *(undefined4 *)param_4->fds_bits = uVar3;
  return 0;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5a89c4
 * Original C line: 12843333
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a5a89c4(uint *param_1,undefined8 param_2,int param_3,fd_set *param_4,timeval *param_5)

{
  int iVar1;
  uint uVar2;
  undefined4 uVar3;
  uint *puVar4;
  fd_set *__readfds;
  fd_set *__writefds;
  fd_set *__exceptfds;
  
  if (((byte)param_1[10] >> 1 & 1) == 0) {
    *(undefined4 *)param_4->fds_bits = 5;
  }
  else {
    __exceptfds = param_4;
    do {
      __writefds = (fd_set *)(long)param_3;
      iVar1 = sigemptyset((sigset_t *)(ulong)*param_1);
      if (iVar1 != -1) {
        puVar4 = (uint *)FUN_0a5a834c();
        if ((puVar4 == param_1) || (puVar4 = (uint *)FUN_0a5a82a8(), puVar4 == param_1)) {
          FUN_0a53a0cc(param_2);
          return iVar1;
        }
        return iVar1;
      }
      uVar2 = select(-1,__readfds,__writefds,__exceptfds,param_5);
    } while (*(int *)(ulong)uVar2 == 4);
    uVar3 = FUN_0a57ffac();
    *(undefined4 *)param_4->fds_bits = uVar3;
  }
  return -1;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5a8a64
 * Original C line: 12843371
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined4
FUN_0a5a8a64(int param_1,fd_set *param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  uint uVar1;
  
  uVar1 = select(param_1,param_2,param_3,param_4,param_5);
  return *(undefined4 *)(ulong)uVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5da0ec
 * Original C line: 12879283
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a5da0ec(int param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  long lVar1;
  float __y;
  float __x;
  undefined1 *puVar2;
  undefined1 auVar3 [16];
  undefined1 auStack_4b0 [8];
  undefined8 local_4a8;
  undefined8 uStack_4a0;
  undefined8 local_498;
  undefined8 uStack_490;
  undefined8 local_488;
  undefined8 uStack_480;
  undefined8 local_478;
  undefined1 *local_470;
  undefined1 **ppuStack_468;
  undefined1 *puStack_460;
  undefined8 uStack_458;
  undefined1 auStack_42c [1024];
  char local_2c;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  puVar2 = auStack_4b0;
  ppuStack_468 = &local_470;
  local_2c = '\x15';
  uStack_458 = 0xffffff80ffffffc8;
  local_4a8 = param_2;
  uStack_4a0 = param_3;
  local_498 = param_4;
  uStack_490 = param_5;
  local_488 = param_6;
  uStack_480 = param_7;
  local_478 = param_8;
  local_470 = (undefined1 *)register0x00000008;
  puStack_460 = puVar2;
  recvmsg((int)auStack_42c,(msghdr *)0x400,param_1);
  __x = SUB84(puVar2,0);
  if (local_2c != '\x15') {
    auVar3 = (*(code *)PTR_FUN_0b1cd608)("<redacted-string>");
                    // WARNING: Subroutine does not return
    strcmp(auVar3._0_8_,auVar3._8_8_);
  }
  __y = (float)FUN_0a5e5b74(auStack_42c);
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    // WARNING: Subroutine does not return
    atan2f(__y,__x);
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5da598
 * Original C line: 12879531
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a5da598(int param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  long lVar1;
  uint uVar2;
  int iVar3;
  ulong uVar4;
  int iVar5;
  undefined8 extraout_d0;
  undefined8 uVar6;
  undefined8 extraout_d0_00;
  undefined1 *puVar7;
  undefined1 auVar8 [16];
  undefined1 auStack_4d0 [8];
  undefined8 local_4c8;
  undefined8 uStack_4c0;
  undefined8 local_4b8;
  undefined8 uStack_4b0;
  undefined8 local_4a8;
  undefined8 uStack_4a0;
  undefined8 local_498;
  undefined1 *local_490;
  undefined1 **ppuStack_488;
  undefined1 *puStack_480;
  undefined8 uStack_478;
  undefined1 auStack_44c [1024];
  char local_4c;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  puVar7 = auStack_4d0;
  ppuStack_488 = &local_490;
  local_4c = '\x15';
  uStack_478 = 0xffffff80ffffffc8;
  local_4c8 = param_2;
  uStack_4c0 = param_3;
  local_4b8 = param_4;
  uStack_4b0 = param_5;
  local_4a8 = param_6;
  uStack_4a0 = param_7;
  local_498 = param_8;
  local_490 = (undefined1 *)register0x00000008;
  puStack_480 = puVar7;
  recvmsg((int)auStack_44c,(msghdr *)0x400,param_1);
  uVar2 = DAT_0b1cd8d8;
  if (local_4c != '\x15') {
    auVar8 = (*(code *)PTR_FUN_0b1cd608)("<redacted-string>");
                    // WARNING: Subroutine does not return
    strcmp(auVar8._0_8_,auVar8._8_8_);
  }
  uVar4 = __android_log_print(auStack_44c);
  iVar5 = 0;
  uVar6 = extraout_d0;
  do {
    if (uVar4 <= (ulong)(long)iVar5) {
      if (-1 < iVar5) {
        if (*(long *)(lVar1 + 0x28) != local_48) {
                    // WARNING: Subroutine does not return
          atan2f((float)uVar6,SUB84(puVar7,0));
        }
        return;
      }
      break;
    }
    iVar3 = sigemptyset((sigset_t *)(ulong)uVar2);
    iVar5 = iVar5 + iVar3;
    uVar6 = extraout_d0_00;
  } while (iVar3 != -1);
  auVar8 = (*(code *)PTR_FUN_0b1cd608)("<redacted-string>");
                    // WARNING: Subroutine does not return
  strcmp(auVar8._0_8_,auVar8._8_8_);
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5dc4e4
 * Original C line: 12881379
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a5dc4e4(float param_1,float param_2,int param_3,undefined8 param_4,undefined8 param_5,
                 undefined8 param_6,undefined8 param_7,undefined8 param_8,undefined8 param_9,
                 undefined8 param_10)

{
  long lVar1;
  uint uVar2;
  int iVar3;
  ulong uVar4;
  int iVar5;
  undefined8 extraout_d0;
  undefined8 uVar6;
  undefined8 extraout_d0_00;
  undefined1 *puVar7;
  undefined1 auVar8 [16];
  undefined1 auStack_4d0 [8];
  undefined8 local_4c8;
  undefined8 uStack_4c0;
  undefined8 local_4b8;
  undefined8 uStack_4b0;
  undefined8 local_4a8;
  undefined8 uStack_4a0;
  undefined8 local_498;
  undefined1 *local_490;
  undefined1 **ppuStack_488;
  undefined1 *puStack_480;
  undefined8 uStack_478;
  undefined1 auStack_44c [1024];
  char local_4c;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_4c8 = param_4;
  uStack_4c0 = param_5;
  local_4b8 = param_6;
  uStack_4b0 = param_7;
  local_4a8 = param_8;
  uStack_4a0 = param_9;
  local_498 = param_10;
  if (_DAT_0b418b84 != 0) {
LAB_0a5dc5e4:
    if (*(long *)(lVar1 + 0x28) != local_48) {
                    // WARNING: Subroutine does not return
      atan2f(param_1,param_2);
    }
    return;
  }
  puVar7 = auStack_4d0;
  ppuStack_488 = &local_490;
  local_4c = '\x15';
  uStack_478 = 0xffffff80ffffffc8;
  local_490 = (undefined1 *)register0x00000008;
  puStack_480 = puVar7;
  recvmsg((int)auStack_44c,(msghdr *)0x400,param_3);
  uVar2 = DAT_0b1cd8d0;
  if (local_4c != '\x15') {
    auVar8 = (*(code *)PTR_FUN_0b1cd608)("<redacted-string>");
                    // WARNING: Subroutine does not return
    strcmp(auVar8._0_8_,auVar8._8_8_);
  }
  uVar4 = __android_log_print(auStack_44c);
  iVar5 = 0;
  uVar6 = extraout_d0;
  do {
    param_2 = SUB84(puVar7,0);
    param_1 = (float)uVar6;
    if (uVar4 <= (ulong)(long)iVar5) {
      if (-1 < iVar5) goto LAB_0a5dc5e4;
      break;
    }
    iVar3 = sigemptyset((sigset_t *)(ulong)uVar2);
    iVar5 = iVar5 + iVar3;
    uVar6 = extraout_d0_00;
  } while (iVar3 != -1);
  auVar8 = (*(code *)PTR_FUN_0b1cd608)("<redacted-string>");
                    // WARNING: Subroutine does not return
  strcmp(auVar8._0_8_,auVar8._8_8_);
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5dca1c
 * Original C line: 12881649
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a5dca1c(long param_1,long param_2,undefined8 param_3,fd_set *param_4,timeval *param_5)

{
  timespec *__requested_time;
  int iVar1;
  uint uVar2;
  fd_set *__readfds;
  fd_set *__writefds;
  timespec *ptVar3;
  undefined1 auVar4 [16];
  
  ptVar3 = (timespec *)((param_1 + _DAT_0b418270) - 1U & -_DAT_0b418270);
  __requested_time = (timespec *)0x0;
  if ((ulong)((long)&ptVar3->tv_sec + _DAT_0b418270) <= (ulong)(param_1 + param_2)) {
    __requested_time = ptVar3;
  }
  if (__requested_time != (timespec *)0x0) {
    ptVar3 = (timespec *)((-_DAT_0b418270 & param_1 + param_2) - (long)__requested_time);
    __writefds = (fd_set *)0x4;
    iVar1 = nanosleep(__requested_time,ptVar3);
    if (iVar1 == -1) {
      if (_DAT_0b205d40 != 0) {
        uVar2 = select(-1,__readfds,__writefds,param_4,param_5);
        FUN_0a5da598("<redacted-string>",__requested_time,
                     ptVar3,*(undefined4 *)(ulong)uVar2);
      }
      auVar4 = (*(code *)PTR_FUN_0b1cd608)(&DAT_01ad0bf6);
                    // WARNING: Subroutine does not return
      strcmp(auVar4._0_8_,auVar4._8_8_);
    }
    _DAT_0b205de8 = (long)&ptVar3->tv_sec + _DAT_0b205de8;
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5dcd64
 * Original C line: 12881790
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a5dcd64(long param_1,long param_2,long param_3,fd_set *param_4,timeval *param_5)

{
  ulong uVar1;
  ulong uVar2;
  timespec *__requested_time;
  ulong uVar3;
  int iVar4;
  uint uVar5;
  fd_set *__readfds;
  fd_set *__writefds;
  ulong uVar6;
  ulong uVar7;
  timespec *ptVar8;
  undefined1 auVar9 [16];
  
  uVar3 = (long)param_4->fds_bits + param_1 + param_2;
  uVar6 = -_DAT_0b418270;
  ptVar8 = (timespec *)(_DAT_0b418270 + -1 + param_1 & uVar6);
  uVar7 = _DAT_0b418270 + -1 + param_3 & uVar6;
  uVar1 = (long)&ptVar8->tv_sec + _DAT_0b418270;
  uVar2 = 0;
  if (uVar7 + _DAT_0b418270 <= (ulong)((long)param_4->fds_bits + param_3)) {
    uVar2 = uVar7;
  }
  __requested_time = (timespec *)0x0;
  if (uVar1 <= uVar3) {
    __requested_time = ptVar8;
  }
  if (uVar1 <= (ulong)(param_1 + param_2) && ptVar8 != (timespec *)0x0) {
    __requested_time = (timespec *)(uVar6 & param_1 + param_2);
  }
  if (__requested_time != (timespec *)0x0) {
    uVar3 = uVar6 & uVar3;
    if (uVar2 != 0) {
      uVar3 = uVar2;
    }
    ptVar8 = (timespec *)(uVar3 - (long)__requested_time);
    if (ptVar8 != (timespec *)0x0) {
      __writefds = (fd_set *)0x4;
      iVar4 = nanosleep(__requested_time,ptVar8);
      if (iVar4 == -1) {
        if (_DAT_0b205d40 != 0) {
          uVar5 = select(-1,__readfds,__writefds,param_4,param_5);
          FUN_0a5da598("<redacted-string>",
                       __requested_time,ptVar8,*(undefined4 *)(ulong)uVar5);
        }
        auVar9 = (*(code *)PTR_FUN_0b1cd608)("<redacted-string>");
                    // WARNING: Subroutine does not return
        strcmp(auVar9._0_8_,auVar9._8_8_);
      }
      _DAT_0b205de8 = (long)&ptVar8->tv_sec + _DAT_0b205de8;
    }
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5e7050
 * Original C line: 12889749
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a5e7050(int param_1,fd_set *param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  undefined4 uVar1;
  uint uVar2;
  undefined1 auVar3 [16];
  
  uVar2 = select(param_1,param_2,param_3,param_4,param_5);
  if (DAT_0b1cd8ec != param_1) {
    auVar3 = (*(code *)PTR_FUN_0b1cd608)("<redacted-string>");
                    // WARNING: Subroutine does not return
    strcmp(auVar3._0_8_,auVar3._8_8_);
  }
  uVar1 = *(undefined4 *)(ulong)uVar2;
  FUN_0a5e70a4();
  *(undefined4 *)(ulong)uVar2 = uVar1;
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5e72fc
 * Original C line: 12889875
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a5e72fc(int param_1,undefined8 param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  int iVar1;
  uint uVar2;
  ssize_t sVar3;
  fd_set *__readfds;
  int iVar4;
  undefined1 auVar5 [16];
  char acStack_40 [8];
  long local_38;
  
  sVar3 = readlink((char *)0x0,acStack_40,(size_t)param_3);
  if ((int)sVar3 != -1) {
    local_38 = local_38 + 10000000;
    if (param_1 < 1) {
      return;
    }
    iVar4 = 0;
    do {
      while (iVar1 = pthread_kill(0xb418bf8,(int)acStack_40), iVar1 == 0) {
        iVar4 = iVar4 + 1;
        if (iVar4 == param_1) {
          return;
        }
      }
      uVar2 = select(iVar1,__readfds,param_3,param_4,param_5);
      iVar1 = *(int *)(ulong)uVar2;
    } while (iVar1 == 4);
    if ((iVar1 != 0x6e) && (iVar1 != 0x16)) {
      auVar5 = (*(code *)PTR_FUN_0b1cd608)(&DAT_01add0fc);
                    // WARNING: Subroutine does not return
      strcmp(auVar5._0_8_,auVar5._8_8_);
    }
    param_1 = param_1 - iVar4;
  }
  FUN_0a5e7d68(param_1,param_2);
  FUN_0a5e73d8();
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5e73d8
 * Original C line: 12889918
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a5e73d8(int param_1,timespec *param_2,fd_set *param_3,fd_set *param_4,timeval *param_5)

{
  int __nfds;
  uint uVar1;
  timespec *__readfds;
  timespec *extraout_x1;
  int iVar2;
  undefined1 auVar3 [16];
  
  if (0 < param_1) {
    iVar2 = 0;
    do {
      while (__nfds = sem_timedwait((sem_t *)0xb418bf8,param_2), __nfds != 0) {
        uVar1 = select(__nfds,(fd_set *)__readfds,param_3,param_4,param_5);
        param_2 = extraout_x1;
        if (*(int *)(ulong)uVar1 != 4) {
          auVar3 = (*(code *)PTR_FUN_0b1cd608)(&DAT_01add0fc);
                    // WARNING: Subroutine does not return
          strcmp(auVar3._0_8_,auVar3._8_8_);
        }
      }
      iVar2 = iVar2 + 1;
      param_2 = __readfds;
    } while (iVar2 != param_1);
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5eebb8
 * Original C line: 12894271
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
long FUN_0a5eebb8(int param_1)

{
  long lVar1;
  char cVar2;
  bool bVar3;
  int iVar4;
  int iVar5;
  
  if (((DAT_0b419d28 & 1) == 0) && (iVar5 = thunk_FUN_0a6389d0(&DAT_0b419d28), iVar5 != 0)) {
    _DAT_0b419ce0 = 1;
    _DAT_0b419ce8 = 0;
    thunk_FUN_0a638b2c(&DAT_0b419d28);
  }
  iVar5 = 0;
  do {
    iVar4 = _DAT_0b419ce8;
    if (_DAT_0b419ce8 == iVar5) {
      cVar2 = '\x01';
      bVar3 = (bool)ExclusiveMonitorPass(0xb419ce8,0x10);
      if (bVar3) {
        cVar2 = ExclusiveMonitorsStatus();
        _DAT_0b419ce8 = iVar5 + 1;
      }
      if (cVar2 != '\0') goto LAB_0a5eec1c;
      bVar3 = true;
    }
    else {
      ClearExclusiveLocal();
LAB_0a5eec1c:
      bVar3 = false;
    }
    if ((iVar4 == 2) || (iVar5 = iVar4, bVar3)) {
      while (iVar4 != 0) {
        FUN_0a5ef3e8(&DAT_0b419ce8,2,0xffffffff);
        do {
          iVar4 = _DAT_0b419ce8;
          cVar2 = '\x01';
          bVar3 = (bool)ExclusiveMonitorPass(0xb419ce8,0x10);
          if (bVar3) {
            _DAT_0b419ce8 = 2;
            cVar2 = ExclusiveMonitorsStatus();
          }
        } while (cVar2 != '\0');
      }
      lVar1 = _DAT_0b419ce0 + 1;
      _DAT_0b419ce0 = lVar1;
      recvmsg(0xb4194e0,(msghdr *)0x800,param_1);
      do {
        iVar5 = _DAT_0b419ce8;
        cVar2 = '\x01';
        bVar3 = (bool)ExclusiveMonitorPass(0xb419ce8,0x10);
        if (bVar3) {
          _DAT_0b419ce8 = 0;
          cVar2 = ExclusiveMonitorsStatus();
        }
      } while (cVar2 != '\0');
      if (iVar5 == 2) {
        FUN_0a5ef440(&DAT_0b419ce8,1,0);
      }
      return lVar1;
    }
  } while( true );
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a5eef70
 * Original C line: 12894563
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
bool FUN_0a5eef70(long *param_1,int param_2,undefined8 param_3,undefined8 param_4,undefined8 param_5
                 ,undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  int iVar1;
  msghdr *__message;
  uint uVar2;
  bool bVar3;
  ssize_t sVar4;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 local_70;
  undefined8 uStack_68;
  undefined1 *local_60;
  undefined1 **ppuStack_58;
  undefined8 *puStack_50;
  undefined8 uStack_48;
  
  puStack_50 = &local_90;
  ppuStack_58 = &local_60;
  uVar2 = (int)param_1[1] - *(int *)((long)param_1 + 0xc);
  __message = (msghdr *)0x0;
  if (*param_1 != 0) {
    __message = (msghdr *)(ulong)(uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU));
  }
  uStack_48 = 0xffffff80ffffffd0;
  local_90 = param_3;
  uStack_88 = param_4;
  local_80 = param_5;
  uStack_78 = param_6;
  local_70 = param_7;
  uStack_68 = param_8;
  local_60 = (undefined1 *)register0x00000008;
  sVar4 = recvmsg((int)*param_1 + *(int *)((long)param_1 + 0xc),__message,param_2);
  if ((int)sVar4 < 0) {
    bVar3 = false;
  }
  else {
    iVar1 = *(int *)((long)param_1 + 0xc) + (int)sVar4;
    bVar3 = iVar1 <= (int)param_1[1];
    *(int *)((long)param_1 + 0xc) = iVar1;
  }
  return bVar3;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a62b0f0
 * Original C line: 12920038
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
long FUN_0a62b0f0(float param_1,float param_2,fd_set *param_3,fd_set *param_4,fd_set *param_5,
                 fd_set *param_6,timeval *param_7)

{
  long lVar1;
  int iVar2;
  long lVar3;
  uint uVar4;
  int iVar5;
  int *piVar6;
  long lVar7;
  float extraout_s0;
  fd_set *local_60;
  long local_58;
  
  lVar3 = tpidr_el0;
  local_58 = *(long *)(lVar3 + 0x28);
  if (param_3 != param_4) {
    uVar4 = select((int)param_3,param_4,param_5,param_6,param_7);
    piVar6 = (int *)(ulong)uVar4;
    iVar2 = *piVar6;
    *piVar6 = 0;
    if (((DAT_0b41a6a0 & 1) == 0) && (iVar5 = thunk_FUN_0a6389d0(&DAT_0b41a6a0), iVar5 != 0)) {
                    // try { // try from 0a62b1fc to 0a62b20f has its CatchHandler @ 0a62b228
      uVar4 = getc((FILE *)0x1fbf);
      _DAT_0b41a698 = (ulong)uVar4;
      thunk_FUN_0a638b2c(&DAT_0b41a6a0);
    }
    lVar7 = __strlen_chk(param_3,&local_60,(ulong)param_6 & 0xffffffff,_DAT_0b41a698);
    param_1 = extraout_s0;
    if (*piVar6 == 0) {
      *piVar6 = iVar2;
      if (local_60 == param_4) goto LAB_0a62b1bc;
    }
    else if (local_60 == param_4) {
      if (*piVar6 == 0x22) {
        *(undefined4 *)param_5->fds_bits = 4;
        lVar1 = 0x7fffffffffffffff;
        if (lVar7 < 1) {
          lVar1 = -0x8000000000000000;
        }
        lVar7 = lVar1;
      }
      goto LAB_0a62b1bc;
    }
  }
  lVar7 = 0;
  *(undefined4 *)param_5->fds_bits = 4;
LAB_0a62b1bc:
  if (*(long *)(lVar3 + 0x28) != local_58) {
                    // WARNING: Subroutine does not return
    atan2f(param_1,param_2);
  }
  return lVar7;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a62b240
 * Original C line: 12920098
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
long FUN_0a62b240(float param_1,float param_2,fd_set *param_3,fd_set *param_4,fd_set *param_5,
                 fd_set *param_6,timeval *param_7)

{
  long lVar1;
  int iVar2;
  long lVar3;
  uint uVar4;
  int iVar5;
  int *piVar6;
  long lVar7;
  float extraout_s0;
  fd_set *local_60;
  long local_58;
  
  lVar3 = tpidr_el0;
  local_58 = *(long *)(lVar3 + 0x28);
  if (param_3 != param_4) {
    uVar4 = select((int)param_3,param_4,param_5,param_6,param_7);
    piVar6 = (int *)(ulong)uVar4;
    iVar2 = *piVar6;
    *piVar6 = 0;
    if (((DAT_0b41a6a0 & 1) == 0) && (iVar5 = thunk_FUN_0a6389d0(&DAT_0b41a6a0), iVar5 != 0)) {
                    // try { // try from 0a62b34c to 0a62b35f has its CatchHandler @ 0a62b378
      uVar4 = getc((FILE *)0x1fbf);
      _DAT_0b41a698 = (ulong)uVar4;
      thunk_FUN_0a638b2c(&DAT_0b41a6a0);
    }
    lVar7 = __strlen_chk(param_3,&local_60,(ulong)param_6 & 0xffffffff,_DAT_0b41a698);
    param_1 = extraout_s0;
    if (*piVar6 == 0) {
      *piVar6 = iVar2;
      if (local_60 == param_4) goto LAB_0a62b30c;
    }
    else if (local_60 == param_4) {
      if (*piVar6 == 0x22) {
        *(undefined4 *)param_5->fds_bits = 4;
        lVar1 = 0x7fffffffffffffff;
        if (lVar7 < 1) {
          lVar1 = -0x8000000000000000;
        }
        lVar7 = lVar1;
      }
      goto LAB_0a62b30c;
    }
  }
  lVar7 = 0;
  *(undefined4 *)param_5->fds_bits = 4;
LAB_0a62b30c:
  if (*(long *)(lVar3 + 0x28) != local_58) {
                    // WARNING: Subroutine does not return
    atan2f(param_1,param_2);
  }
  return lVar7;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a62b390
 * Original C line: 12920158
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a62b390(float param_1,float param_2,fd_set *param_3,fd_set *param_4,fd_set *param_5,
                fd_set *param_6,timeval *param_7)

{
  char cVar1;
  long lVar2;
  uint uVar3;
  int iVar4;
  int iVar5;
  int *piVar6;
  ulong uVar7;
  fd_set *__nptr;
  float extraout_s0;
  fd_set *local_70;
  long local_68;
  
  lVar2 = tpidr_el0;
  local_68 = *(long *)(lVar2 + 0x28);
  if (param_3 != param_4) {
    cVar1 = (char)param_3->fds_bits[0];
    __nptr = param_3;
    if ((cVar1 != '-') || (__nptr = (fd_set *)((long)param_3->fds_bits + 1), __nptr != param_4)) {
      uVar3 = select((int)param_3,param_4,param_5,param_6,param_7);
      piVar6 = (int *)(ulong)uVar3;
      iVar4 = *piVar6;
      *piVar6 = 0;
      if (((DAT_0b41a6a0 & 1) == 0) && (iVar5 = thunk_FUN_0a6389d0(&DAT_0b41a6a0), iVar5 != 0)) {
                    // try { // try from 0a62b4d0 to 0a62b4e3 has its CatchHandler @ 0a62b4fc
        uVar3 = getc((FILE *)0x1fbf);
        _DAT_0b41a698 = (__locale_t)(ulong)uVar3;
        thunk_FUN_0a638b2c(&DAT_0b41a6a0);
      }
      uVar7 = strtoll_l((char *)__nptr,(char **)&local_70,(int)param_6,_DAT_0b41a698);
      param_1 = extraout_s0;
      if (*piVar6 == 0) {
        *piVar6 = iVar4;
        if (local_70 != param_4) goto LAB_0a62b468;
        if (0xffff < uVar7) goto LAB_0a62b4b0;
      }
      else {
        if (local_70 != param_4) goto LAB_0a62b468;
        if ((uVar7 >> 0x10 != 0) || (*piVar6 == 0x22)) {
LAB_0a62b4b0:
          *(undefined4 *)param_5->fds_bits = 4;
          iVar4 = 0xffff;
          goto LAB_0a62b474;
        }
      }
      iVar4 = -(int)uVar7;
      if (cVar1 != '-') {
        iVar4 = (int)uVar7;
      }
      goto LAB_0a62b474;
    }
  }
LAB_0a62b468:
  iVar4 = 0;
  *(undefined4 *)param_5->fds_bits = 4;
LAB_0a62b474:
  if (*(long *)(lVar2 + 0x28) != local_68) {
                    // WARNING: Subroutine does not return
    atan2f(param_1,param_2);
  }
  return iVar4;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a62b514
 * Original C line: 12920228
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int FUN_0a62b514(float param_1,float param_2,fd_set *param_3,fd_set *param_4,fd_set *param_5,
                fd_set *param_6,timeval *param_7)

{
  char cVar1;
  long lVar2;
  uint uVar3;
  int iVar4;
  int iVar5;
  int *piVar6;
  ulong uVar7;
  fd_set *__nptr;
  float extraout_s0;
  fd_set *local_70;
  long local_68;
  
  lVar2 = tpidr_el0;
  local_68 = *(long *)(lVar2 + 0x28);
  if (param_3 != param_4) {
    cVar1 = (char)param_3->fds_bits[0];
    __nptr = param_3;
    if ((cVar1 != '-') || (__nptr = (fd_set *)((long)param_3->fds_bits + 1), __nptr != param_4)) {
      uVar3 = select((int)param_3,param_4,param_5,param_6,param_7);
      piVar6 = (int *)(ulong)uVar3;
      iVar4 = *piVar6;
      *piVar6 = 0;
      if (((DAT_0b41a6a0 & 1) == 0) && (iVar5 = thunk_FUN_0a6389d0(&DAT_0b41a6a0), iVar5 != 0)) {
                    // try { // try from 0a62b654 to 0a62b667 has its CatchHandler @ 0a62b680
        uVar3 = getc((FILE *)0x1fbf);
        _DAT_0b41a698 = (__locale_t)(ulong)uVar3;
        thunk_FUN_0a638b2c(&DAT_0b41a6a0);
      }
      uVar7 = strtoll_l((char *)__nptr,(char **)&local_70,(int)param_6,_DAT_0b41a698);
      param_1 = extraout_s0;
      if (*piVar6 == 0) {
        *piVar6 = iVar4;
        if (local_70 != param_4) goto LAB_0a62b5ec;
        if (uVar7 >> 0x20 != 0) goto LAB_0a62b634;
      }
      else {
        if (local_70 != param_4) goto LAB_0a62b5ec;
        if ((uVar7 >> 0x20 != 0) || (*piVar6 == 0x22)) {
LAB_0a62b634:
          *(undefined4 *)param_5->fds_bits = 4;
          iVar4 = -1;
          goto LAB_0a62b5f8;
        }
      }
      iVar4 = -(int)uVar7;
      if (cVar1 != '-') {
        iVar4 = (int)uVar7;
      }
      goto LAB_0a62b5f8;
    }
  }
LAB_0a62b5ec:
  iVar4 = 0;
  *(undefined4 *)param_5->fds_bits = 4;
LAB_0a62b5f8:
  if (*(long *)(lVar2 + 0x28) != local_68) {
                    // WARNING: Subroutine does not return
    atan2f(param_1,param_2);
  }
  return iVar4;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a62b698
 * Original C line: 12920298
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
long FUN_0a62b698(float param_1,float param_2,fd_set *param_3,fd_set *param_4,fd_set *param_5,
                 fd_set *param_6,timeval *param_7)

{
  int iVar1;
  char cVar2;
  long lVar3;
  uint uVar4;
  int iVar5;
  int *piVar6;
  longlong lVar7;
  long lVar8;
  fd_set *__nptr;
  float extraout_s0;
  fd_set *local_70;
  long local_68;
  
  lVar3 = tpidr_el0;
  local_68 = *(long *)(lVar3 + 0x28);
  if (param_3 != param_4) {
    cVar2 = (char)param_3->fds_bits[0];
    __nptr = param_3;
    if ((cVar2 != '-') || (__nptr = (fd_set *)((long)param_3->fds_bits + 1), __nptr != param_4)) {
      uVar4 = select((int)param_3,param_4,param_5,param_6,param_7);
      piVar6 = (int *)(ulong)uVar4;
      iVar1 = *piVar6;
      *piVar6 = 0;
      if (((DAT_0b41a6a0 & 1) == 0) && (iVar5 = thunk_FUN_0a6389d0(&DAT_0b41a6a0), iVar5 != 0)) {
                    // try { // try from 0a62b7c8 to 0a62b7db has its CatchHandler @ 0a62b7f4
        uVar4 = getc((FILE *)0x1fbf);
        _DAT_0b41a698 = (__locale_t)(ulong)uVar4;
        thunk_FUN_0a638b2c(&DAT_0b41a6a0);
      }
      lVar7 = strtoll_l((char *)__nptr,(char **)&local_70,(int)param_6,_DAT_0b41a698);
      param_1 = extraout_s0;
      if (*piVar6 == 0) {
        *piVar6 = iVar1;
        if (local_70 != param_4) goto LAB_0a62b76c;
      }
      else {
        if (local_70 != param_4) goto LAB_0a62b76c;
        if (*piVar6 == 0x22) {
          *(undefined4 *)param_5->fds_bits = 4;
          lVar8 = -1;
          goto LAB_0a62b778;
        }
      }
      lVar8 = -lVar7;
      if (cVar2 != '-') {
        lVar8 = lVar7;
      }
      goto LAB_0a62b778;
    }
  }
LAB_0a62b76c:
  lVar8 = 0;
  *(undefined4 *)param_5->fds_bits = 4;
LAB_0a62b778:
  if (*(long *)(lVar3 + 0x28) != local_68) {
                    // WARNING: Subroutine does not return
    atan2f(param_1,param_2);
  }
  return lVar8;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a62b80c
 * Original C line: 12920367
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
long FUN_0a62b80c(float param_1,float param_2,fd_set *param_3,fd_set *param_4,fd_set *param_5,
                 fd_set *param_6,timeval *param_7)

{
  int iVar1;
  char cVar2;
  long lVar3;
  uint uVar4;
  int iVar5;
  int *piVar6;
  longlong lVar7;
  long lVar8;
  fd_set *__nptr;
  float extraout_s0;
  fd_set *local_70;
  long local_68;
  
  lVar3 = tpidr_el0;
  local_68 = *(long *)(lVar3 + 0x28);
  if (param_3 != param_4) {
    cVar2 = (char)param_3->fds_bits[0];
    __nptr = param_3;
    if ((cVar2 != '-') || (__nptr = (fd_set *)((long)param_3->fds_bits + 1), __nptr != param_4)) {
      uVar4 = select((int)param_3,param_4,param_5,param_6,param_7);
      piVar6 = (int *)(ulong)uVar4;
      iVar1 = *piVar6;
      *piVar6 = 0;
      if (((DAT_0b41a6a0 & 1) == 0) && (iVar5 = thunk_FUN_0a6389d0(&DAT_0b41a6a0), iVar5 != 0)) {
                    // try { // try from 0a62b93c to 0a62b94f has its CatchHandler @ 0a62b968
        uVar4 = getc((FILE *)0x1fbf);
        _DAT_0b41a698 = (__locale_t)(ulong)uVar4;
        thunk_FUN_0a638b2c(&DAT_0b41a6a0);
      }
      lVar7 = strtoll_l((char *)__nptr,(char **)&local_70,(int)param_6,_DAT_0b41a698);
      param_1 = extraout_s0;
      if (*piVar6 == 0) {
        *piVar6 = iVar1;
        if (local_70 != param_4) goto LAB_0a62b8e0;
      }
      else {
        if (local_70 != param_4) goto LAB_0a62b8e0;
        if (*piVar6 == 0x22) {
          *(undefined4 *)param_5->fds_bits = 4;
          lVar8 = -1;
          goto LAB_0a62b8ec;
        }
      }
      lVar8 = -lVar7;
      if (cVar2 != '-') {
        lVar8 = lVar7;
      }
      goto LAB_0a62b8ec;
    }
  }
LAB_0a62b8e0:
  lVar8 = 0;
  *(undefined4 *)param_5->fds_bits = 4;
LAB_0a62b8ec:
  if (*(long *)(lVar3 + 0x28) != local_68) {
                    // WARNING: Subroutine does not return
    atan2f(param_1,param_2);
  }
  return lVar8;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a62b980
 * Original C line: 12920436
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a62b980(undefined1 param_1 [16],float param_2,fd_set *param_3,fd_set *param_4,
                 fd_set *param_5,__locale_t param_6,timeval *param_7)

{
  int iVar1;
  long lVar2;
  uint uVar3;
  int iVar4;
  int *piVar5;
  int __base;
  fd_set *pfVar6;
  float extraout_s0;
  float fVar7;
  fd_set *local_50;
  long local_48;
  
  lVar2 = tpidr_el0;
  local_48 = *(long *)(lVar2 + 0x28);
  if (param_3 == param_4) {
LAB_0a62ba1c:
    fVar7 = 0.0;
  }
  else {
    pfVar6 = param_5;
    uVar3 = select((int)param_3,param_4,param_5,(fd_set *)param_6,param_7);
    __base = (int)pfVar6;
    piVar5 = (int *)(ulong)uVar3;
    iVar1 = *piVar5;
    *piVar5 = 0;
    if (((DAT_0b41a6a0 & 1) == 0) && (iVar4 = thunk_FUN_0a6389d0(&DAT_0b41a6a0), iVar4 != 0)) {
                    // try { // try from 0a62ba64 to 0a62ba77 has its CatchHandler @ 0a62ba94
      __base = 0;
      uVar3 = getc((FILE *)0x1fbf);
      _DAT_0b41a698 = (ulong)uVar3;
      thunk_FUN_0a638b2c(&DAT_0b41a6a0);
    }
    strtoull_l((char *)param_3,(char **)&local_50,__base,param_6);
    fVar7 = extraout_s0;
    if (*piVar5 == 0) {
      *piVar5 = iVar1;
      if (local_50 == param_4) goto LAB_0a62ba28;
      goto LAB_0a62ba1c;
    }
    if (local_50 != param_4) goto LAB_0a62ba1c;
    if (*piVar5 != 0x22) goto LAB_0a62ba28;
  }
  *(undefined4 *)param_5->fds_bits = 4;
LAB_0a62ba28:
  if (*(long *)(lVar2 + 0x28) != local_48) {
                    // WARNING: Subroutine does not return
    atan2f(fVar7,param_2);
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a62baac
 * Original C line: 12920495
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a62baac(undefined1 param_1 [16],float param_2,fd_set *param_3,fd_set *param_4,
                 fd_set *param_5,fd_set *param_6,timeval *param_7)

{
  int iVar1;
  long lVar2;
  uint uVar3;
  int iVar4;
  int *piVar5;
  float __y;
  fd_set *local_50;
  long local_48;
  
  lVar2 = tpidr_el0;
  local_48 = *(long *)(lVar2 + 0x28);
  if (param_3 == param_4) {
LAB_0a62bb48:
    __y = 0.0;
  }
  else {
    uVar3 = select((int)param_3,param_4,param_5,param_6,param_7);
    piVar5 = (int *)(ulong)uVar3;
    iVar1 = *piVar5;
    *piVar5 = 0;
    if (((DAT_0b41a6a0 & 1) == 0) && (iVar4 = thunk_FUN_0a6389d0(&DAT_0b41a6a0), iVar4 != 0)) {
                    // try { // try from 0a62bb90 to 0a62bba3 has its CatchHandler @ 0a62bbc0
      uVar3 = getc((FILE *)0x1fbf);
      _DAT_0b41a698 = (ulong)uVar3;
      thunk_FUN_0a638b2c(&DAT_0b41a6a0);
    }
    __y = strtof((char *)param_3,(char **)&local_50);
    if (*piVar5 == 0) {
      *piVar5 = iVar1;
      if (local_50 == param_4) goto LAB_0a62bb54;
      goto LAB_0a62bb48;
    }
    if (local_50 != param_4) goto LAB_0a62bb48;
    if (*piVar5 != 0x22) goto LAB_0a62bb54;
  }
  *(undefined4 *)param_5->fds_bits = 4;
LAB_0a62bb54:
  if (*(long *)(lVar2 + 0x28) != local_48) {
                    // WARNING: Subroutine does not return
    atan2f(__y,param_2);
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a62bbd8
 * Original C line: 12920547
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a62bbd8(undefined1 param_1 [16],float param_2,fd_set *param_3,fd_set *param_4,
                 fd_set *param_5,fd_set *param_6,timeval *param_7)

{
  int iVar1;
  long lVar2;
  uint uVar3;
  int iVar4;
  int *piVar5;
  float __y;
  double dVar6;
  fd_set *local_60;
  long local_58;
  
  lVar2 = tpidr_el0;
  local_58 = *(long *)(lVar2 + 0x28);
  if (param_3 == param_4) {
LAB_0a62bc7c:
    __y = 2.2969287e-05;
  }
  else {
    uVar3 = select((int)param_3,param_4,param_5,param_6,param_7);
    piVar5 = (int *)(ulong)uVar3;
    iVar1 = *piVar5;
    *piVar5 = 0;
    if (((DAT_0b41a6a0 & 1) == 0) && (iVar4 = thunk_FUN_0a6389d0(&DAT_0b41a6a0), iVar4 != 0)) {
                    // try { // try from 0a62bccc to 0a62bcdf has its CatchHandler @ 0a62bcf8
      uVar3 = getc((FILE *)0x1fbf);
      _DAT_0b41a698 = (ulong)uVar3;
      thunk_FUN_0a638b2c(&DAT_0b41a6a0);
    }
    dVar6 = strtod((char *)param_3,(char **)&local_60);
    __y = SUB84(dVar6,0);
    if (*piVar5 == 0) {
      *piVar5 = iVar1;
      if (local_60 == param_4) goto LAB_0a62bc8c;
      goto LAB_0a62bc7c;
    }
    if (local_60 != param_4) goto LAB_0a62bc7c;
    if (*piVar5 != 0x22) goto LAB_0a62bc8c;
  }
  *(undefined4 *)param_5->fds_bits = 4;
LAB_0a62bc8c:
  if (*(long *)(lVar2 + 0x28) != local_58) {
                    // WARNING: Subroutine does not return
    atan2f(__y,param_2);
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a635d34
 * Original C line: 12924665
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a635d34(ulong *param_1,undefined1 param_2 [16],undefined1 param_3 [16],int param_4,
                 fd_set *param_5,fd_set *param_6,fd_set *param_7,timeval *param_8)

{
  long lVar1;
  uint uVar2;
  uint *puVar3;
  char *extraout_x0;
  char *pcVar4;
  ulong uVar5;
  char *__s2;
  undefined1 *puVar6;
  ulong uVar7;
  float extraout_s0;
  float extraout_s0_00;
  float fVar8;
  double __x;
  float __x_00;
  undefined4 uVar9;
  char acStack_458 [1024];
  long local_58;
  
  uVar9 = param_3._4_4_;
  __x_00 = param_3._0_4_;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  pcVar4 = acStack_458;
  uVar2 = select(param_4,param_5,param_6,param_7,param_8);
  puVar3 = (uint *)(ulong)uVar2;
  uVar2 = *puVar3;
  pow(__x,(double)CONCAT44(uVar9,__x_00));
  if ((int)extraout_x0 != 0) {
    pcVar4 = extraout_x0;
    if ((int)extraout_x0 == -1) {
      pcVar4 = (char *)(ulong)*puVar3;
    }
    if ((int)pcVar4 != 0x16) {
                    // WARNING: Subroutine does not return
      strcmp(pcVar4,__s2);
    }
    pcVar4 = "<redacted-string>";
  }
  if (*pcVar4 == '\0') {
    pcVar4 = acStack_458;
    FUN_0a636a54(acStack_458);
  }
  *puVar3 = uVar2;
  uVar5 = __android_log_print(pcVar4);
  if (0xffffffffffffffef < uVar5) {
                    // WARNING: Subroutine does not return
    thunk_FUN_0a62d9d4(param_1);
  }
  if (uVar5 < 0x17) {
    puVar6 = (undefined1 *)((long)param_1 + 1);
    *(char *)param_1 = (char)((int)uVar5 << 1);
    fVar8 = extraout_s0;
    if (uVar5 == 0) goto LAB_0a635e20;
  }
  else {
    uVar7 = uVar5 + 0x10 & 0xfffffffffffffff0;
    puVar6 = (undefined1 *)thunk_FUN_0a62d3fc(uVar7);
    param_1[1] = uVar5;
    param_1[2] = (ulong)puVar6;
    *param_1 = uVar7 | 1;
    fVar8 = extraout_s0_00;
  }
  fVar8 = acosf(fVar8);
LAB_0a635e20:
  puVar6[uVar5] = 0;
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    // WARNING: Subroutine does not return
    atan2f(fVar8,__x_00);
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a636a54
 * Original C line: 12925012
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
void FUN_0a636a54(int param_1)

{
  long lVar1;
  undefined8 in_x4;
  undefined8 in_x5;
  undefined8 in_x6;
  undefined8 in_x7;
  long lVar2;
  float __y;
  undefined8 *puVar3;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined8 *puStack_60;
  undefined8 uStack_58;
  
  lVar1 = tpidr_el0;
  lVar2 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  puVar3 = &local_90;
  uStack_58 = 0xffffff80ffffffe0;
  local_90 = in_x4;
  uStack_88 = in_x5;
  local_80 = in_x6;
  uStack_78 = in_x7;
  local_70 = (undefined1 *)register0x00000008;
  puStack_60 = puVar3;
  recvmsg(param_1,(msghdr *)0x400,0x1a9af26);
  if (*(long *)(lVar1 + 0x28) != lVar2) {
                    // WARNING: Subroutine does not return
    atan2f(__y,SUB84(puVar3,0));
  }
  return;
}

/*
 * Source: libil2cpp.so.c
 * Function: select
 * Original C line: 12939583
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int select(int __nfds,fd_set *__readfds,fd_set *__writefds,fd_set *__exceptfds,timeval *__timeout)

{
  int iVar1;
  
  iVar1 = select(__nfds,__readfds,__writefds,__exceptfds,__timeout);
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: poll
 * Original C line: 12940551
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int poll(pollfd *__fds,nfds_t __nfds,int __timeout)

{
  int iVar1;
  
  iVar1 = poll(__fds,__nfds,__timeout);
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: inet_pton
 * Original C line: 12940765
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int inet_pton(int __af,char *__cp,void *__buf)

{
  int iVar1;
  
  iVar1 = inet_pton(__af,__cp,__buf);
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: getaddrinfo
 * Original C line: 12940778
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int getaddrinfo(char *__name,char *__service,addrinfo *__req,addrinfo **__pai)

{
  int iVar1;
  
  iVar1 = getaddrinfo(__name,__service,__req,__pai);
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: inet_ntop
 * Original C line: 12940791
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
char * inet_ntop(int __af,void *__cp,char *__buf,socklen_t __len)

{
  char *pcVar1;
  
  pcVar1 = inet_ntop(__af,__cp,__buf,__len);
  return pcVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: getnameinfo
 * Original C line: 12940815
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int getnameinfo(sockaddr *__sa,socklen_t __salen,char *__host,socklen_t __hostlen,char *__serv,
               socklen_t __servlen,uint __flags)

{
  int iVar1;
  
  iVar1 = getnameinfo(__sa,__salen,__host,__hostlen,__serv,__servlen,__flags);
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: socket
 * Original C line: 12940842
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int socket(int __domain,int __type,int __protocol)

{
  int iVar1;
  
  iVar1 = socket(__domain,__type,__protocol);
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: setsockopt
 * Original C line: 12940855
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int setsockopt(int __fd,int __level,int __optname,void *__optval,socklen_t __optlen)

{
  int iVar1;
  
  iVar1 = setsockopt(__fd,__level,__optname,__optval,__optlen);
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: connect
 * Original C line: 12940868
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int connect(int __fd,sockaddr *__addr,socklen_t __len)

{
  int iVar1;
  
  iVar1 = connect(__fd,__addr,__len);
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: bind
 * Original C line: 12940881
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int bind(int __fd,sockaddr *__addr,socklen_t __len)

{
  int iVar1;
  
  iVar1 = bind(__fd,__addr,__len);
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: getsockopt
 * Original C line: 12940894
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int getsockopt(int __fd,int __level,int __optname,void *__optval,socklen_t *__optlen)

{
  int iVar1;
  
  iVar1 = getsockopt(__fd,__level,__optname,__optval,__optlen);
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: getpeername
 * Original C line: 12940907
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int getpeername(int __fd,sockaddr *__addr,socklen_t *__len)

{
  int iVar1;
  
  iVar1 = getpeername(__fd,__addr,__len);
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: accept
 * Original C line: 12940946
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
int accept(int __fd,sockaddr *__addr,socklen_t *__addr_len)

{
  int iVar1;
  
  iVar1 = accept(__fd,__addr,__addr_len);
  return iVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: send
 * Original C line: 12940972
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
ssize_t send(int __fd,void *__buf,size_t __n,int __flags)

{
  ssize_t sVar1;
  
  sVar1 = send(__fd,__buf,__n,__flags);
  return sVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: sendmsg
 * Original C line: 12940998
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
ssize_t sendmsg(int __fd,msghdr *__message,int __flags)

{
  ssize_t sVar1;
  
  sVar1 = sendmsg(__fd,__message,__flags);
  return sVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: recvmsg
 * Original C line: 12941024
 * Categories: network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
ssize_t recvmsg(int __fd,msghdr *__message,int __flags)

{
  ssize_t sVar1;
  
  sVar1 = recvmsg(__fd,__message,__flags);
  return sVar1;
}

