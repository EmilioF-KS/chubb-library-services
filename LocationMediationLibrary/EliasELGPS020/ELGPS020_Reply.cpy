000100****************************************************************  00010000
000200*    COPYBOOK ELGPS020                     CREATED 12/20/2013  *  00020000
000300*    ELIAS INFORMATION                                         *  00030000
000400*                                                              *  00040000
000500****************************************************************  00050000
000600 01  FILLER                            PIC X(44)                  00060000
000700     VALUE '*** ELGPS020-REC                         ***'.        00070000
000800 01  ELGPS020-REC.                                                00080000
000900     05  ELGPS020-TRANS                PIC X(09).                 00090000
001000     05  ELGPS020-ERR-IND              PIC X(01).                 00100000
001100     05  ELGPS020-MSG                  PIC X(80).                 00110000
001200     05  ELGPS020-MATCH-TYPE           PIC X(01).                 00120000
001200*WR#28966 --START                                                 00121001
001300     05  ELGPS020-MATCH-TYPE-DATA      PIC X(2180).               00130003
001400     05  ELGPS020-MATCH-TYPE-DATA-A    REDEFINES                  00140001
001500         ELGPS020-MATCH-TYPE-DATA.                                00150000
001700         10  ELGPS020-PPC-CODE-A            PIC X(08).            00170000
001800         10  ELGPS020-PPC-CODE-A-CONV       PIC X(04).            00180000
001900         10  ELGPS020-PPC-CODE-A-FILLER     PIC X(04).            00190000
002000*WR#28966 --END                                                   00200000
002100         10  ELGPS020-FIRE-DISTRICT-NA      PIC X(30).            00210000
002200         10  ELGPS020-SUBRBN-DIST-IND       PIC X(01).            00220000
002300         10  ELGPS020-MS-SUBRBN-CLASS9-IND  PIC X(01).            00230000
002400         10  ELGPS020-MS-CERT-FD-CREDIT-IND PIC X(01).            00240000
002500         10  ELGPS020-NC-FD-CERT-IND        PIC X(01).            00250000
002600         10  ELGPS020-ND-FD-NUMBER          PIC X(04).            00260000
002700         10  ELGPS020-NJ-FIRE-RELIEF-CODE   PIC X(03).            00270000
002710*WR#28966 --START                                                 00271003
002800         10  ELGPS020-ADDRESS-REPLY-FILLER  PIC X(2123).          00280002
002900     05  ELGPS020-MATCH-TYPE-DATA-Z         REDEFINES             00290000
003000         ELGPS020-MATCH-TYPE-DATA.                                00300000
003100         10  ELGPS020-REC-COUNT             PIC X(02).            00310000
003200         10  ELGPS020-ZIP-REPLY-INFO        OCCURS 99 TIMES       00320003
003400                                        INDEXED BY PPC-INDX.      00340000
003500             15  ELGPS020-PPC-CODE-Z        PIC X(08).            00350000
003600             15  ELGPS020-PPC-CODE-Z-CONV   PIC X(04).            00360000
003700             15  ELGPS020-PPC-CODE-Z-FILLER PIC X(04).            00370000
003800*WR#28966 --END                                                   00380000
003900             15  ELGPS020-PERCENT           PIC X(06).            00390000
004000                                                                  00400000
