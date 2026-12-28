/* Direct UDP/socket call candidates
 * Redacted research extract from libil2cpp.so.c.
 * String literals are replaced with <redacted-string>.
 * These are decompiler outputs, not verified standalone C programs.
 */

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a598e84
 * Original C line: 12829942
 * Categories: direct_udp, network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8
FUN_0a598e84(long param_1,void *param_2,fd_set *param_3,uint param_4,int *param_5,sockaddr *param_6,
            socklen_t *param_7)

{
  int iVar1;
  uint uVar2;
  ssize_t sVar3;
  fd_set *__readfds;
  fd_set *__writefds;
  fd_set *__exceptfds;
  sockaddr *__timeout;
  
  do {
    __exceptfds = (fd_set *)(ulong)param_4;
    __writefds = param_3;
    __timeout = param_6;
    sVar3 = recvfrom(*(int *)(param_1 + 4),param_2,(size_t)param_3,param_4,param_6,param_7);
    iVar1 = (int)sVar3;
    if (iVar1 != -1) {
      if (((param_3 == (fd_set *)0x0) || (iVar1 != 0)) || (*(int *)(param_1 + 0x18) == 1)) {
        *param_5 = iVar1;
        return 0;
      }
      uVar2 = select(0,__readfds,__writefds,__exceptfds,(timeval *)__timeout);
      *(undefined4 *)(ulong)uVar2 = 4;
      break;
    }
    uVar2 = select(-1,__readfds,__writefds,__exceptfds,(timeval *)__timeout);
  } while (*(int *)(ulong)uVar2 == 4);
  FUN_0a5985c8(param_1);
  return 0xfffffffd;
}

/*
 * Source: libil2cpp.so.c
 * Function: FUN_0a599214
 * Original C line: 12830163
 * Categories: direct_udp, network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
undefined8
FUN_0a599214(long param_1,sockaddr *param_2,socklen_t param_3,void *param_4,int param_5,uint param_6
            ,int *param_7)

{
  uint uVar1;
  ssize_t sVar2;
  fd_set *__readfds;
  fd_set *__writefds;
  fd_set *__exceptfds;
  sockaddr *__timeout;
  
  if (param_6 == 0) {
    param_6 = 0;
  }
  else {
    if ((param_6 & 0xffff7fe8) != 0) {
      *(undefined4 *)(param_1 + 0x14) = 0x273d;
      return 0xfffffffd;
    }
    param_6 = param_6 & 0x8007;
  }
  do {
    __exceptfds = (fd_set *)(ulong)param_6;
    __writefds = (fd_set *)(long)param_5;
    __timeout = param_2;
    sVar2 = sendto(*(int *)(param_1 + 4),param_4,(size_t)(long)param_5,param_6,param_2,param_3);
    if ((int)sVar2 != -1) {
      *param_7 = (int)sVar2;
      return 0;
    }
    uVar1 = select(-1,__readfds,__writefds,__exceptfds,(timeval *)__timeout);
  } while (*(int *)(ulong)uVar1 == 4);
  FUN_0a5985c8(param_1);
  return 0xfffffffd;
}

/*
 * Source: libil2cpp.so.c
 * Function: recvfrom
 * Original C line: 12940959
 * Categories: direct_udp, network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
ssize_t recvfrom(int __fd,void *__buf,size_t __n,int __flags,sockaddr *__addr,socklen_t *__addr_len)

{
  ssize_t sVar1;
  
  sVar1 = recvfrom(__fd,__buf,__n,__flags,__addr,__addr_len);
  return sVar1;
}

/*
 * Source: libil2cpp.so.c
 * Function: sendto
 * Original C line: 12941011
 * Categories: direct_udp, network_api
 * Redacted decompiler extract; not necessarily standalone/compilable.
 */
ssize_t sendto(int __fd,void *__buf,size_t __n,int __flags,sockaddr *__addr,socklen_t __addr_len)

{
  ssize_t sVar1;
  
  sVar1 = sendto(__fd,__buf,__n,__flags,__addr,__addr_len);
  return sVar1;
}

