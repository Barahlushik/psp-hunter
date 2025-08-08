package util

import (
	"go.uber.org/zap"
	"go.uber.org/zap/zapcore"
	"os"
)

var Logger *zap.Logger

func InitLogger() {
	encoderCfg := zapcore.EncoderConfig{
		TimeKey:        "timestamp",
		LevelKey:       "level",
		NameKey:        "logger",
		CallerKey:      "caller",
		MessageKey:     "message",
		StacktraceKey:  "stacktrace",
		LineEnding:     zapcore.DefaultLineEnding,
		EncodeLevel:    zapcore.LowercaseLevelEncoder, // info, error, debug
		EncodeTime:     zapcore.ISO8601TimeEncoder,    // 2025-08-05T15:04:05.000Z
		EncodeDuration: zapcore.SecondsDurationEncoder,
		EncodeCaller:   zapcore.ShortCallerEncoder, // file:line
	}
	writer := zapcore.Lock(os.Stdout)
	level := zapcore.InfoLevel

	core := zapcore.NewCore(
		zapcore.NewJSONEncoder(encoderCfg), //
		writer,
		level,
	)

	Logger = zap.New(core, zap.AddCaller(), zap.AddStacktrace(zapcore.ErrorLevel))
}

func SyncLogger() {
	_ = Logger.Sync()
}
