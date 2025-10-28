      ******************************************************************
      * COPYBOOK EICP37P1
      * SIZE -   4830
      *
      * CREATED:        10/18/16
      * SERVICE:        CRP37X2 ICC POLICY CONTRACT ASSOCIATION
      * OPERATION:      AssociateContractNumber37X2
      ******************************************************************
       01 CP37P1-MSG-REPLY.
        02 CP37P1-ASSOC-CNTRCT-NO-REPLY.
           05 CP37P1-REPLY-STATUS.
              10 CP37P1-STATUS-CODE                         PIC X(01).
              10 CP37P1-ERR-MSG-CNT                         PIC 9(04).
              10 CP37P1-ERR-DATA OCCURS 10 TIMES
                                 INDEXED BY X-CP37P1-ERR-DATA.
                 15 CP37P1-ERR-CODE                         PIC X(10).
                 15 CP37P1-ERR-SVRTY-LVL-CODE               PIC X(01).
                 15 CP37P1-ERR-DESC                         PIC X(255).
                 15 CP37P1-ERR-FILLER1                      PIC X(75).
                 15 CP37P1-ERR-SRC-ID                       PIC X(50).
                 15 CP37P1-ERR-FILLER2                      PIC X(75).
           05 CP37P1-REPLY-DATA.
              15  CP37P1-POL-PREFIX-CODE                    PIC X(03).
              15  CP37P1-CNTRCT-NO                          PIC X(10).
              15  CP37P1-SRC-SYS-POL-NO                     PIC X(25).
              15  CP37P1-PRE-ASSOC-CNTRCT-NO-IND            PIC X(01).
              15  CP37P1-SVC-TRANS-TSTAMP                   PIC X(26).
              15  CP37P1-FILLER3                            PIC X(100).
